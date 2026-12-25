# Changes

## v3.2.9-mod.2 · 2026-12-25

Android 3.2.9-mod.2 (131) and Wear OS 1.0.13 (105). Update both apps to enable automatic voltage scaling.

- The phone sends the active wheel’s lower and upper voltage limits with every reading. The watch uses these instead of a fixed 78–100.8 V range.
- If the limits are unavailable or invalid, the arc stays neutral. The measured voltage is still shown. The arc alone is clamped at either end.
- Enlarged the voltage and power digits by about 37% while keeping the units smaller. Long signed values fit the existing screen width.
- Added watch unit tests for wheel changes, threshold updates, missing or invalid limits, and out-of-range readings. This release has not been tested on a physical wheel.

## v3.2.9-mod.1 · 2026-12-22

Based on [WheelLog Android 3.2.9](https://github.com/Wheellog/Wheellog.Android/commit/c9724bd66db99d4b720c1325dee7eb17d88cd72c), including the Wear OS 1.0.11 module. Original contributor credits and GPL-3.0 licensing are preserved. This repository starts from a source snapshot. See the [upstream history](https://github.com/Wheellog/Wheellog.Android/commits/3.2.9/) for earlier contributions.

- Replaced battery percentage and temperature on the main watch view with voltage and signed power. Each readout has its own matching arc. Kept the original Wear OS transport, other pages and tap actions.
- Changed the phone and watch application IDs and labels for side-by-side installation. Namespaced Android broadcasts so the two phone apps do not respond to each other's internal events.
- Adjusted Gradle repositories and build settings. Removed the unused legacy Android APT plugin and the upstream debug keystore configuration. Added the Gradle distribution checksum. The public source uses the Android SDK's default local debug signing setup.
- Retained upstream test fixtures. Omitted upstream publishing automation, funding configuration and signing material. Third-party services that require credentials may need separate configuration.
- Verified live readings at low load. High-load riding, regenerative braking and wheel control commands were not tested on hardware.

