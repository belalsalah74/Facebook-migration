# Facebook Migration Manager — GitHub Pages

A browser-only checklist for reviewing Facebook archive data and tracking migration progress.

## Open the app

After GitHub Pages deployment completes, open:

https://belalsalah74.github.io/Facebook-migration/

If Pages is not enabled automatically, open **Settings → Pages** and choose **GitHub Actions** as the build and deployment source. The workflow in `.github/workflows/pages.yml` deploys the static site on every push to `main`.

## Use

1. Download your Facebook information from Facebook as a ZIP, preferably in JSON format.
2. Open the Pages site and choose **Import Facebook ZIP**.
3. Search and filter Liked Pages, Following, Groups, and Saved items.
4. Edit an item to update its Facebook URL, status, or notes.
5. Export CSV for a spreadsheet, or export a JSON backup to preserve all progress.

## Storage and privacy

- The app runs in your browser. It does not need a Python server or SQLite.
- Imported data and progress are stored in browser IndexedDB on the device/browser where you opened the site.
- Your archive ZIP is read locally and is not uploaded to GitHub Pages.
- The repository contains only the app source, not your Facebook archive or personal migration database.
- Browser storage is device/browser-specific. Use **Export backup** before clearing site data or changing browsers.

## Import support and limitations

The importer reads JSON and HTML files in Facebook ZIP archives and recognizes common archive paths for liked Pages, following, groups, and saved items. Facebook changes its export structure over time; if a particular list is not recognized, it may need an importer update. Importing the archive does not perform actions on Facebook. Open the item and complete Like, Follow, Join, or Save yourself, then record the result.

The app does not request Facebook passwords or session cookies, automate Facebook actions, or bypass CAPTCHA/checkpoints.

## Local development

Serve this directory with any static web server, for example:

```sh
python -m http.server 8000
```

Then open http://localhost:8000.
