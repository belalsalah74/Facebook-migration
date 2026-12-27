# Facebook Migration Manager — Android / Termux

Phone-first Facebook migration tracker for Liked Pages, followed people and Pages, groups, and saved collection items.

## Install on Android

1. Install Termux from [F-Droid](https://f-droid.org/packages/com.termux/) or [official GitHub releases](https://github.com/termux/termux-app/releases).
2. In Termux run:

```sh
pkg update -y
pkg install git python -y
git clone https://github.com/belalsalah74/Facebook-migration.git
cd Facebook-migration
bash bootstrap-termux.sh
```

The bootstrap script reconstructs and extracts the source archive, initializes the local SQLite schema, and starts the app. Then open `http://127.0.0.1:8765/phone` in Chrome or Brave.

See [README-ANDROID.md](README-ANDROID.md) for restore, backup, and usage details.

## Privacy

This repository deliberately excludes populated Facebook databases, Facebook archive ZIPs, exported lists, and personal inventory data. On first launch the app creates an empty database on your phone. Import your own archive ZIP through the app or restore your own private `migration.db` backup.

The server binds to `127.0.0.1` by default. It does not collect Facebook passwords or cookies.

## What it does

- Mobile queues for Pages, followed people/Pages, groups, and saved collection items.
- Opens verified Facebook links and tracks migration outcomes.
- Supports URL resolution, CSV exports, and local SQLite backups.

It does not automatically click Like, Follow, Join, or Save in Facebook. You perform those actions in Facebook and record the result here. It does not bypass CAPTCHA, checkpoints, or platform safeguards.
