# Hours to Buy

A small app that turns a price into hours of after-tax work. The person using it types a price, and the app shows how many hours of your after-tax pay that price is. A home-screen widget shows the hours, not the pay rate.

This is a standalone app. It is not part of Edge Panels or Sex Gong.

## Current status

Source is in this folder, at version 1.2 (version code 3). It is sideload only. It is not on the Play Store.

## Who it's for

The person who wants to see a price as hours of after-tax work.

## Package and stack

- Package name: `island.singh.hourstobuy`
- Version: 1.2 (version code 3)
- Language: Java 17, no AndroidX libraries
- min SDK 26 (Android 8), compile and target SDK 35
- Android Gradle Plugin 8.7.3
- No special phone permissions

## What's in this folder

- `app/` — the Android app source
- `local.properties.example` and `.env.example` — placeholder names for the pay figure (the real number stays in a local-only file)

## How to build

1. Install Android Studio (it includes the Android SDK). You also need Java 17.
2. This project does not include the usual `gradlew` helper. The first time you open the folder in Android Studio, it may offer to add a Gradle wrapper — say yes. If you build from the command line, install Gradle 8.11 or newer yourself.
3. Copy `local.properties.example` to `local.properties`. Android Studio will also add an `sdk.dir` line pointing at the SDK. Set `MONTHLY_TAKE_HOME` to your monthly after-tax take-home pay (not hourly, not gross). The app turns that into an hourly figure using a 40-hour week and 52 weeks. Never commit `local.properties`.
4. In Android Studio: Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Sideload the debug APK onto the phone that will use it. Type a price in the app. The widget shows the last result and opens the app when tapped.

The pay rate is baked in at build time so the person using it cannot change it by accident. It is not shown in the widget.

## Do not put in git

The pay figure, `local.properties`, keystores, or APKs. Do not copy a bundled Android SDK into this repo either.

## To-do

- Add a Gradle wrapper so a command-line build is one step
- Keep the pay rate out of this repo
