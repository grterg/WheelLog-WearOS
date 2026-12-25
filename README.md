# WheelLog Mod for Wear OS

[Русская инструкция](README.ru.md) · [Download both APKs](https://github.com/grterg/WheelLog-WearOS/releases/latest) · [Build from source](BUILD.md)

See your electric unicycle’s **battery voltage and signed power** alongside speed and PWM on one watch screen. The Android app connects to the wheel over Bluetooth. It sends readings to the paired watch through the Wear OS Data Layer. No extra relay app is needed.

![WheelLog Wear OS dashboard illustration with synthetic speed, voltage, power and PWM readings](docs/dashboard.svg)

An independent modification of [WheelLog Android 3.2.9](https://github.com/Wheellog/Wheellog.Android/tree/3.2.9). The first release was tested with a Samsung Galaxy Watch4 Classic and a Begode EUC at low load. The automatic voltage scale has been tested in software only.

## Install the matching pair

**Upgrading for automatic voltage scaling?** Update both the phone and watch from the same release. The phone sends the voltage limits and the watch uses them to draw the green arc. No manual range entry on the watch is needed.

| Device | Download |
| --- | --- |
| Android phone | [WheelLog-Mod-Phone.apk](https://github.com/grterg/WheelLog-WearOS/releases/latest/download/WheelLog-Mod-Phone.apk) |
| Wear OS watch | [WheelLog-Mod-Watch.apk](https://github.com/grterg/WheelLog-WearOS/releases/latest/download/WheelLog-Mod-Watch.apk) |

1. Install **both** packages from the same release. The mod uses its own app ID and signing certificate. It can coexist with the Play Store version but cannot exchange watch data with it.
2. Open **WheelLog Mod** on your phone. Review the first-run prompts. Disconnect the original app from the wheel, then select your EUC with the Bluetooth button in the mod.
3. Open **WheelLog Mod** on your watch. Tap the watch icon in the phone app. You can also enable automatic watch connection in the phone app settings.
4. Check the readings against the phone while stationary. Set up your alerts in the mod before riding. Original app preferences are stored separately.

For wireless watch installation, see the [ADB guide](BUILD.md#install-the-watch-apk). The watch needs its paired Android phone. It does not connect directly to the wheel.

## Read the two arcs

| Position | Meaning |
| --- | --- |
| Left, green | Battery voltage. The arc follows the connected wheel’s voltage range from WheelLog. The large number shows the measured voltage even outside the range. |
| Right, cyan or orange | Power in watts. The arc shows magnitude. Negative readings are orange and keep the minus sign. The scale starts at 1,000 W and grows in 500 W steps as higher peaks arrive. |

WheelLog uses the series cell count for the active wheel, as detected or configured on the phone. The lower limit is the per-cell tilt-back setting (default 3.30 V) multiplied by this count. The upper limit is 4.20 V per cell. For example, a 20S pack with the default setting gives 66–84 V and a 24S pack gives 79.2–100.8 V. The arc updates with each reading. If the range is missing or invalid, including with an older phone app, the watch leaves the arc unfilled and still shows the voltage. Check the wheel profile on the phone if the range looks wrong.

The power scale resets when the view is recreated. Neither arc sets a controller limit. **The last reading can remain on screen after a disconnect.** Check the update time and keep your wheel’s alarms enabled.

A single tap sends the original horn command, and a double tap toggles the light on supported wheels. Scroll for additional pages configured on the phone.

## Project

- [Build, verification and installation](BUILD.md) · [Changes from upstream](CHANGELOG.md)
- [Report an issue](https://github.com/grterg/WheelLog-WearOS/issues/new) with your wheel model, Android and Wear OS versions, and steps to reproduce. Remove locations, account names, serial numbers, Bluetooth addresses and ride logs before posting.
- Based on the work of [WheelLog contributors](https://github.com/Wheellog/Wheellog.Android/graphs/contributors). Distributed under [GPL-3.0](LICENSE). This is an unofficial build.

