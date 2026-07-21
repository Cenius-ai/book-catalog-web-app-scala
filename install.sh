#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

echo "=== Book Catalog — Install ==="

# --- Ensure directories exist --------------------------------------------
mkdir -p public/fonts data

# --- Download fonts (non-fatal — app renders fine with system fallback) ---
echo "--- Downloading fonts ---"

UA="Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"

download_font() {
  local family="$1" weight="$2" outname="$3"
  local css_url="https://fonts.googleapis.com/css2?family=${family}:wght@${weight}"
  local tmp_css="/tmp/font-${outname}.css"

  if curl -sSf -A "$UA" "$css_url" -o "$tmp_css" 2>/dev/null; then
    # Extract woff2 URLs; take the last one (usually the latin subset, broadest coverage)
    local woff2_url
    woff2_url=$(grep -o 'https://[^)]*\.woff2' "$tmp_css" | tail -1)
    if [ -n "$woff2_url" ]; then
      if curl -sSf -A "$UA" "$woff2_url" -o "public/fonts/${outname}.woff2" 2>/dev/null; then
        echo "  Downloaded ${outname}"
      else
        echo "  WARNING: failed to download ${outname} — using system font fallback"
      fi
    else
      echo "  WARNING: could not find woff2 URL for ${outname}"
    fi
    rm -f "$tmp_css"
  else
    echo "  WARNING: could not fetch font CSS for ${outname} — using system font fallback"
  fi
}

download_font "Space+Grotesk" "400" "space-grotesk-400"
download_font "Space+Grotesk" "500" "space-grotesk-500"
download_font "Space+Grotesk" "600" "space-grotesk-600"
download_font "Space+Grotesk" "700" "space-grotesk-700"
download_font "JetBrains+Mono" "400"  "jetbrains-mono-400"
download_font "JetBrains+Mono" "500"  "jetbrains-mono-500"

# --- Compile --------------------------------------------------------------
echo "--- Compiling project (sbt compile) ---"
sbt -Dsbt.log.noformat=true -batch compile

echo "=== Install complete ==="
