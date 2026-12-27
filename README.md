# Facebook Migration Manager — Android / Termux

A local-first, phone-friendly migration tracker for Liked Pages, followed people and Pages, groups, and saved collection items.

## Quick install

Install Termux from F-Droid or the official Termux GitHub releases. In Termux:

```sh
pkg update -y
pkg install git python -y
git clone https://github.com/belalsalah74/Facebook-migration.git
cd Facebook-migration
bash install-termux.sh
```

Then open `http://127.0.0.1:8765/phone` in Chrome or Brave. Keep Termux running. See [README-ANDROID.md](README-ANDROID.md) for details.

## Personal data is not in this repository

The repository intentionally excludes populated Facebook databases, archive ZIPs, exported lists, and private inventory data. The app creates an empty SQLite database locally; import your own Facebook archive ZIP through the app or restore your own private database backup.

## What it does

- Mobile queues for Pages, followed people/Pages, groups, and saved collection items.
- Opens verified Facebook URLs and tracks migration outcomes.
- Supports URL resolution, CSV exports, and local SQLite backups.
- Runs on Android in Termux and binds to `127.0.0.1` by default.

It does not automatically click Like, Follow, Join, or Save in Facebook. You perform the action in Facebook and record the result here. It does not collect Facebook credentials or session cookies, or bypass CAPTCHA/checkpoints.
