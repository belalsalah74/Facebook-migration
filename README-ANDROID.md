# Android / Termux guide

## Fresh installation

Install Termux from [F-Droid](https://f-droid.org/packages/com.termux/) or [official Termux GitHub releases](https://github.com/termux/termux-app/releases). Avoid the obsolete Play Store build.

In Termux:

```sh
pkg update -y
pkg install git python -y
git clone https://github.com/belalsalah74/Facebook-migration.git
cd Facebook-migration
bash bootstrap-termux.sh
```

The bootstrap script reconstructs the source files, initializes an empty SQLite database, and starts the app. Open `http://127.0.0.1:8765/phone` in Chrome or Brave. Keep Termux running. Stop with Ctrl+C.

## Import your Facebook archive

Use the app's **Import Facebook archive** page to import your own downloaded Facebook ZIP. The source repository does not contain your archive, exported lists, or populated database.

## Restore progress

If you have a private `migration.db` backup, stop the app and copy it into `data/`:

```sh
mkdir -p data
cp ~/storage/downloads/migration.db data/migration.db
```

Keep a separate backup before replacing any database.

## Backups

Use **Download database backup** in the app regularly and keep the resulting file private.

## Notes

- The server binds to `127.0.0.1` by default; it is not exposed to Wi-Fi.
- The phone version opens Facebook links and tracks progress. It does not inject taps into the Facebook app.
- No Facebook passwords or session cookies are requested or stored.
