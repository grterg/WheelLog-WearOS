# Build and install

## Verify a release

Download the two APK files and `SHA256SUMS.txt` from the [same release](https://github.com/grterg/WheelLog-WearOS/releases/latest). Compare the digests using `Get-FileHash *.apk -Algorithm SHA256` in PowerShell or `sha256sum -c SHA256SUMS.txt` on Linux.

The signing certificate SHA-256 fingerprint for both releases is

```text
B47D54F3C2D021C5D05DAFDEE1B7DB82FD717B657B35F23B90449C97356BDB3D
```

Check both files with Android SDK Build Tools.

```sh
apksigner verify --print-certs WheelLog-Mod-Phone.apk
apksigner verify --print-certs WheelLog-Mod-Watch.apk
```

## Install the watch APK

Install the phone APK on Android. Pair the phone and watch normally in the watch companion app. Install [Android SDK Platform Tools](https://developer.android.com/tools/releases/platform-tools) on the computer.

On the watch enable developer options, ADB debugging and wireless debugging. Keep the computer and watch on the same Wi-Fi network. In the wireless debugging menu choose pairing by code. Replace the placeholders below with the values displayed by the watch.

```sh
adb pair WATCH_IP:PAIRING_PORT
adb connect WATCH_IP:CONNECTION_PORT
adb -s WATCH_IP:CONNECTION_PORT install -r WheelLog-Mod-Watch.apk
adb disconnect WATCH_IP:CONNECTION_PORT
```

Enter the pairing code at the prompt. The connection port appears on the main wireless debugging screen and usually differs from the pairing port. Disable debugging after installation. No debugging connection is needed while riding.

## Build a matching pair

Run the voltage scale unit tests with `./gradlew :wearos:testReleaseUnitTest`. They run on the build computer without a watch.

Use JDK 21, Android SDK Platform 35, Build Tools 35.0.0 and the included Gradle 8.13 wrapper. Set `ANDROID_HOME` and `JAVA_HOME` for your environment. The initial build downloads dependencies from Google, Maven Central, the Gradle plugin portal and JitPack.

```sh
./gradlew :app:assembleRelease :wearos:assembleRelease -x lintVitalRelease
```

On Windows use `gradlew.bat`. The two unsigned files are under `app/build/outputs/apk/release/` and `wearos/build/outputs/apk/release/`. For a private build, sign both with the **same personal signing key** stored outside the repository. The public release key is not included. Self-signed builds cannot update APKs signed with a different certificate.

For development, `./gradlew :app:assembleDebug :wearos:assembleDebug` on the same machine uses the standard Android development keystore. Both debug packages use the `.debug` suffix. External service credentials are optional for the watch dashboard. Keep any credentials in your own untracked `local.properties`.

The app ID for both release modules is `com.cooper.wheellog.ride`. The [Wear OS Data Layer](https://developer.android.com/training/wearables/data/overview) requires matching package names and signatures. Open the watch app manually if Wear OS restricts launching it from the phone.

