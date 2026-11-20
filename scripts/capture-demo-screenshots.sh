#!/usr/bin/env bash
# Capture MEI de Bolso demo screenshots into docs/screenshots/.
# Requires a connected device/emulator with API 34+ and adb on PATH.
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$ROOT/docs/screenshots"
PKG="com.meidebolso"
ACTIVITY="$PKG/.MainActivity"
SERIAL="${ANDROID_SERIAL:-}"
UI_XML="/tmp/meidebolso-ui.xml"

if [[ -z "$SERIAL" ]]; then
  SERIAL="$(adb devices | awk '/\tdevice$/{print $1; exit}')"
fi
if [[ -z "$SERIAL" ]]; then
  echo "No adb device found. Connect a device/emulator and retry." >&2
  exit 1
fi

adb -s "$SERIAL" wait-for-device
mkdir -p "$OUT"

echo "Installing debug APK on $SERIAL..."
(
  cd "$ROOT"
  ./gradlew :app:installDebug
)

adb -s "$SERIAL" shell pm clear "$PKG" >/dev/null
adb -s "$SERIAL" shell am start -W -n "$ACTIVITY" >/dev/null
sleep 2

dump_ui() {
  adb -s "$SERIAL" shell uiautomator dump /sdcard/ui.xml >/dev/null
  adb -s "$SERIAL" pull /sdcard/ui.xml "$UI_XML" >/dev/null
}

tap_text() {
  local needle="$1"
  dump_ui
  local coords
  coords="$(python3 - "$needle" "$UI_XML" <<'PY'
import re, sys
from pathlib import Path
needle = sys.argv[1]
xml = Path(sys.argv[2]).read_text(encoding="utf-8", errors="ignore")

def center(groups):
    x1, y1, x2, y2 = map(int, groups)
    return f"{(x1 + x2) // 2} {(y1 + y2) // 2}"

patterns = [
    r'text="%s"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"' % re.escape(needle),
    r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"[^>]*text="%s"' % re.escape(needle),
    r'content-desc="%s"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"' % re.escape(needle),
    r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"[^>]*content-desc="%s"' % re.escape(needle),
]
for pattern in patterns:
    match = re.search(pattern, xml)
    if match:
        print(center(match.groups()[-4:]))
        raise SystemExit(0)

pattern = re.compile(
    r'text="([^"]*%s[^"]*)"[^>]*clickable="true"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"'
    % re.escape(needle)
)
match = pattern.search(xml)
if match:
    print(center(match.groups()[1:]))
    raise SystemExit(0)
pattern = re.compile(
    r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"[^>]*clickable="true"[^>]*text="([^"]*%s[^"]*)"'
    % re.escape(needle)
)
match = pattern.search(xml)
if match:
    print(center(match.groups()[:4]))
    raise SystemExit(0)
sys.exit(2)
PY
)" || {
    echo "Could not find on-screen text: $needle" >&2
    exit 1
  }
  # shellcheck disable=SC2086
  adb -s "$SERIAL" shell input tap $coords
  sleep 1.5
}

has_text() {
  local needle="$1"
  dump_ui
  python3 - "$needle" "$UI_XML" <<'PY'
import sys
from pathlib import Path
needle = sys.argv[1]
xml = Path(sys.argv[2]).read_text(encoding="utf-8", errors="ignore")
sys.exit(0 if needle in xml else 1)
PY
}

swipe_up() {
  adb -s "$SERIAL" shell input swipe 540 1700 540 700 350
  sleep 1.0
}

swipe_down() {
  adb -s "$SERIAL" shell input swipe 540 700 540 1700 350
  sleep 1.0
}

shot() {
  local name="$1"
  adb -s "$SERIAL" exec-out screencap -p > "$OUT/$name"
  echo "Wrote $OUT/$name"
}

scroll_until() {
  local needle="$1"
  local attempts="${2:-12}"
  local i
  for ((i = 0; i < attempts; i++)); do
    if has_text "$needle"; then
      return 0
    fi
    swipe_up
  done
  echo "Could not scroll to text: $needle" >&2
  exit 1
}

scroll_to_top() {
  local i
  for ((i = 0; i < 10; i++)); do
    if has_text "Trocar perfil de demonstração"; then
      return 0
    fi
    swipe_down
  done
  echo "Could not scroll back to hub top" >&2
  exit 1
}

rm -f "$OUT"/*.png

shot "01-profile-selection.png"

tap_text "Prestador"
sleep 1
shot "02-provider-clients.png"

# Advance through Prestador hub sections.
swipe_up
shot "03-provider-services.png"

scroll_until "Orçamentos"
swipe_up
shot "04-provider-quotes.png"

scroll_until "Recibos"
swipe_up
shot "05-provider-receipts.png"

scroll_until "Estimativa DAS (demo)"
# Keep finance metrics in view; avoid overscrolling past content.
shot "06-provider-revenue-das.png"

scroll_to_top
tap_text "Trocar perfil de demonstração"
sleep 1
tap_text "Cliente"
sleep 1
shot "07-client-quotes.png"

if has_text "Aprovar"; then
  tap_text "Aprovar"
  sleep 1
fi
if has_text "Pagar (demo)"; then
  tap_text "Pagar (demo)"
  sleep 1.5
fi
# Prefer comprovantes in view when present.
if has_text "Comprovantes de pagamento"; then
  :
fi
shot "08-client-receipts.png"

tap_text "Trocar perfil de demonstração"
sleep 1
shot "09-demo-controls.png"

echo "Done. Screenshots are in $OUT"
ls -1 "$OUT"
