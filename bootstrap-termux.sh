#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail
cd "$(dirname "$0")"
shopt -s nullglob
parts=(fb-migration-manager-android-source.tar.gz.b64.part*)
if [ "${#parts[@]}" -ne 9 ]; then
  echo "Expected 9 source archive parts; found ${#parts[@]}." >&2
  exit 1
fi
cat "${parts[@]}" | base64 -d > .fbmm-source.tar.gz
tar -xzf .fbmm-source.tar.gz --no-same-owner
rm -f .fbmm-source.tar.gz
exec bash install-termux.sh
