## Template

This repository is a starter Android app for new Jetpack Compose projects.

It includes:

- a single `:app` module
- Kotlin and Jetpack Compose
- Material 3
- Hilt
- AndroidX SplashScreen
- one root screen with no navigation or sample feature screens

## Package

The starter package is:

```text
com.ostraszynski.template
```

The app namespace and application ID are configured in:

```text
app/build.gradle.kts
```

When creating a new app from this template, replace the starter namespace and
application ID with your app's package name before publishing or distributing
builds.

## Build

Build the debug APK with:

```sh
./gradlew :app:assembleDebug
```
