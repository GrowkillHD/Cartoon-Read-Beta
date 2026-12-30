"""Walk through Cartoon Read's screens on an emulator, saving a screenshot of each.

usage: device_test.py APK OUTPUT_DIR
Needs a booted emulator image that allows `adb root`.
"""
import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

PKG = 'app.cartoonread'
apk, out = sys.argv[1], sys.argv[2]
os.makedirs(out, exist_ok=True)
failures = []
shot_count = 0


def adb(*args, check=True, binary=False):
    result = subprocess.run(['adb', *args], capture_output=True, check=check, timeout=300)
    return result.stdout if binary else result.stdout.decode(errors='replace')


def sh(command, check=True):
    return adb('shell', command, check=check)


def shot(name):
    global shot_count
    shot_count += 1
    with open(f'{out}/{shot_count:02d}-{name}.png', 'wb') as image:
        image.write(adb('exec-out', 'screencap', '-p', binary=True))


def dump():
    for _ in range(5):
        sh('rm -f /sdcard/ui.xml', check=False)
        sh('uiautomator dump /sdcard/ui.xml', check=False)
        text = adb('exec-out', 'cat', '/sdcard/ui.xml', check=False)
        try:
            return list(ET.fromstring(text).iter('node'))
        except ET.ParseError:
            time.sleep(1)
    return []


def center(node):
    x1, y1, x2, y2 = map(int, re.findall(r'\d+', node.get('bounds')))
    return (x1 + x2) // 2, (y1 + y2) // 2


def labels():
    return [v for n in dump() for v in (n.get('text'), n.get('content-desc')) if v]


def find(label, exact=True, nodes=None):
    for node in dump() if nodes is None else nodes:
        for value in (node.get('text'), node.get('content-desc')):
            if value and (value == label if exact else label.lower() in value.lower()):
                return node
    return None


def wait(label, timeout=30, exact=True):
    end = time.time() + timeout
    while time.time() < end:
        node = find(label, exact)
        if node is not None:
            return node
        time.sleep(1)
    raise AssertionError(f'"{label}" never appeared')


def tap_at(x, y, pause=2.0):
    sh(f'input tap {x} {y}')
    time.sleep(pause)


def tap(label, timeout=30, exact=True):
    tap_at(*center(wait(label, timeout, exact)))


def type_search(text):
    tap('Search')
    for char in text:
        # One at a time: the emulator drops characters that arrive together.
        sh('input keyevent KEYCODE_SPACE' if char == ' ' else f'input text {char}')
    sh('input keyevent KEYCODE_ENTER')
    time.sleep(3)


def swipe_up():
    sh('input swipe 540 1700 540 1000 400')
    time.sleep(1)


def scroll_to(label, swipes=15):
    for _ in range(swipes):
        node = find(label)
        if node is not None:
            return node
        swipe_up()
    raise AssertionError(f'"{label}" not found after scrolling')


def stored_switches():
    prefs = sh(f'cat /data/data/{PKG}/shared_prefs/{PKG}_preferences.xml')
    return {key: value == 'true' for key, value in re.findall(r'name="([^"]+)" value="(true|false)"', prefs)}


def switch_on(node, name):
    """A settings switch is invisible to uiautomator, so tap its row twice and see what the first tap stored.

    name is part of the preference key the row stores.
    """
    x, y = center(node)
    before = stored_switches()
    tap_at(x, y)
    after = stored_switches()
    tap_at(x, y)
    changed = {key: value for key, value in after.items() if name in key and before.get(key) != value}
    expect(len(changed) == 1, f'tapping the row changed {changed}')
    key, value = changed.popitem()
    return key, not value


def on_screen(label):
    return find(label) is not None


def expect(condition, message):
    if not condition:
        raise AssertionError(message)


def launch():
    sh(f'am force-stop {PKG}')
    sh(f'monkey -p {PKG} -c android.intent.category.LAUNCHER 1', check=False)
    wait('Library', 90)
    time.sleep(2)


def open_settings(category):
    launch()
    tap('More')
    tap('Settings')
    tap(category)


def step(function):
    name = function.__name__
    print(f'== {name}', flush=True)
    try:
        function()
        print('   passed', flush=True)
    except Exception as error:
        failures.append(f'{name}: {error}')
        print(f'   FAILED: {error}\n   on screen: {labels()[:60]}', flush=True)
        shot(f'failed-{name}')


def setup():
    adb('root')
    adb('wait-for-device')
    time.sleep(5)
    adb('install', '-r', apk)
    sh(f'pm grant {PKG} android.permission.POST_NOTIFICATIONS', check=False)
    for scale in ('window_animation_scale', 'transition_animation_scale', 'animator_duration_scale'):
        sh(f'settings put global {scale} 0')
    # The first launch creates the preferences. Then skip onboarding and install extensions without system prompts.
    sh(f'monkey -p {PKG} -c android.intent.category.LAUNCHER 1', check=False)
    time.sleep(40)
    shot('first-launch')
    sh(f'am force-stop {PKG}')
    path = f'/data/data/{PKG}/shared_prefs/{PKG}_preferences.xml'
    prefs = sh(f'cat {path}', check=False)
    if '</map>' not in prefs:
        prefs = "<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\n<map>\n</map>\n"
    prefs = prefs.replace('</map>', '<boolean name="__APP_STATE_onboarding_complete" value="true" />\n'
                                    '<string name="extension_installer">PRIVATE</string>\n</map>')
    with open(f'{out}/prefs.xml', 'w') as file:
        file.write(prefs)
    adb('push', f'{out}/prefs.xml', '/data/local/tmp/prefs.xml')
    os.remove(f'{out}/prefs.xml')
    owner = sh(f'stat -c %u:%g /data/data/{PKG}').strip()
    sh(f'mkdir -p /data/data/{PKG}/shared_prefs && cp /data/local/tmp/prefs.xml {path} '
       f'&& chown -R {owner} /data/data/{PKG}/shared_prefs && restorecon -R /data/data/{PKG}/shared_prefs')
    adb('logcat', '-c', check=False)


def home():
    launch()
    for tab in ('Library', 'Updates', 'History', 'Browse', 'More'):
        expect(on_screen(tab), f'no {tab} tab')
    shot('library')
    tap('History')
    shot('history-tab')


def extension_store():
    open_settings('Browse')
    tap('Extension stores')
    wait('Keiyoushi')
    shot('extension-stores')


def install_extensions():
    launch()
    tap('Browse')
    tap('Extensions')
    time.sleep(15)
    shot('extensions-list')
    for name in ('Asura Scans', 'MangaDex'):
        launch()
        tap('Browse')
        tap('Extensions')
        time.sleep(5)
        type_search(name)
        wait(name, 60)
        tap('Install', 30)
        time.sleep(20)
        shot(f'installed-{name.split()[0].lower()}')


series_title = None


def open_series(source, query, title_part):
    global series_title
    launch()
    tap('Browse')
    tap(source, 30)
    time.sleep(10)
    type_search(query)
    node = wait(title_part, 60, exact=False)
    series_title = node.get('text') or node.get('content-desc')
    tap_at(*center(node))
    wait('More options', 30)
    time.sleep(12)


def series_page():
    try:
        open_series('Asura Scans', 'Max-Level Newbie', 'Max-Level Newbie')
    except AssertionError as error:
        print(f'   Asura Scans unavailable here ({error}), using MangaDex', flush=True)
        shot('asura-unavailable')
        open_series('MangaDex', 'Solo Leveling', 'Solo Leveling')
    shot('series-page')
    seen = labels()
    print(f'   on screen: {seen[:40]}', flush=True)
    expect('Rating' in seen and 'Readers' in seen, 'rating and reader rows missing')
    expect(any(v.endswith('/ 10') or v == 'No record' for v in seen), 'no rating text')


def add_to_favorites():
    tap('More options')
    shot('series-menu')
    tap('Add to favorites')
    time.sleep(3)
    shot('series-gold-border')
    tap('More options')
    wait('Remove from favorites')
    shot('series-menu-after')
    launch()
    time.sleep(3)
    shot('library-gold-border')


def reader():
    launch()
    expect(series_title, 'no series was added')
    tap(series_title, 30, exact=False)
    tap('Chapter ', 30, exact=False)
    time.sleep(25)
    shot('reader')
    # With tap zones off, a tap at the edge opens the menu instead of turning the page.
    tap_at(40, 1200)
    shot('reader-edge-tap')


def reader_settings():
    open_settings('Reader')
    expect(on_screen('Long strip'), 'default reading mode is not long strip')
    shot('reader-settings')
    for label, name, wanted in (('Load ahead only on Wi-Fi', 'load_ahead', False),
                                ('Skip duplicate chapters', 'skip_dupe', True)):
        key, on = switch_on(scroll_to(label), name)
        expect(on == wanted, f'{key} is {on}')
    shot('reader-settings-skip')
    # The paged and long strip viewers each have their own "Tap zones" and "Split wide pages" rows.
    split = {}
    for _ in range(20):
        nodes = dump()
        for title in [n for n in nodes if n.get('text') == 'Tap zones' and center(n)[1] < 2100]:
            below = [n for n in nodes if n.get('text') == 'Disabled' and 0 < center(n)[1] - center(title)[1] < 150]
            expect(below, 'tap zones are not disabled')
        for title in [n for n in nodes if n.get('text') == 'Split wide pages' and 350 < center(n)[1] < 2250]:
            key, on = switch_on(title, 'split')
            if key not in split:
                shot(f'reader-settings-{key}')
            split[key] = on
        if len(split) == 2:
            break
        swipe_up()
    expect(split == {'pref_dual_page_split': True, 'pref_dual_page_split_webtoon': True}, f'split pages: {split}')


def gold_border_setting():
    open_settings('Appearance')
    key, on = switch_on(scroll_to('Gold favorite border'), 'gold_favorite_border')
    expect(on, f'{key} is off by default')
    shot('appearance-setting')
    tap('Gold favorite border')
    launch()
    time.sleep(3)
    shot('library-border-off')
    open_settings('Appearance')
    scroll_to('Gold favorite border')
    tap('Gold favorite border')


def about():
    launch()
    tap('More')
    expect(on_screen('Made by GrowkillHD'), 'no credit on More')
    shot('more')
    tap('About')
    expect(on_screen('Creator'), 'no creator entry')
    shot('about')
    tap('Check for updates')
    shot('update-check')


setup()
for function in (home, extension_store, install_extensions, series_page, add_to_favorites, reader,
                 reader_settings, gold_border_setting, about):
    step(function)

crashes = adb('logcat', '-d', '-b', 'crash', check=False)
with open(f'{out}/logcat.txt', 'w') as file:
    file.write(adb('logcat', '-d', '-t', '4000', check=False))
with open(f'{out}/crashes.txt', 'w') as file:
    file.write(crashes)
if PKG in crashes:
    failures.append('the app crashed, see crashes.txt')
    print(crashes[-3000:])
print('\nFAILURES:\n' + '\n'.join(failures) if failures else '\nAll steps passed')
sys.exit(1 if failures else 0)
