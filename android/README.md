# anarc for Android

The Android app, in the same repository as the desktop player. It streams from YouTube Music, uses Spotify for personalized home content, search and recommendations, and keeps everything on the phone.

This is an independent, unofficial client. It isn't affiliated with or endorsed by YouTube, Google or Spotify.

## Build

Needs JDK 21 and the Android SDK (compile SDK 37). From this folder:

```sh
echo "sdk.dir=$HOME/Library/Android/sdk" > local.properties   # or set ANDROID_HOME
./gradlew :app:assembleFossDebug
```

The `foss` flavor has the updater but no Cast; `gms` adds Cast; `izzy` has neither, for F-Droid-style builds. A release build is signed with `app/keystore/release.keystore` and the `STORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD` environment variables.

Application ID: `me.deeven.anarc`. The URL scheme is `anarc://`.

## Upstream

This app is a rebrand of [Meld](https://github.com/FrancescoGrazioso/Meld) by Francesco Grazioso, which is itself built on [Metrolist](https://github.com/MetrolistGroup/Metrolist) by Mo Agamy and contributors. Both are GPL-3.0. The original copyright notices and the full contributor credits are kept in the source and in the app's About screen.

The code in this folder remains under the GPL-3.0 (see `LICENSE`); the anarc name, icon and links are this project's.
