# LiquidGlass-iOS26-A26

LSPosed/Xposed Android project for a Samsung One UI lock-screen visual customization prototype.

## Build
- Open this repository in Android Studio, or push it to GitHub.
- GitHub Actions builds a debug APK on every push (`.github/workflows/build.yml`).
- Download `LiquidGlass-debug-apk` from the workflow run's Artifacts section.

## Install / activate
1. Install the APK.
2. Open LSPosed Manager → Modules → enable **Liquid Glass iOS 26**.
3. Select **System UI (`com.android.systemui`)** in Scope.
4. Reboot.
5. Open the companion app to view the feature status and settings.

## Current implementation
- LSPosed module entry point and module metadata.
- SystemUI-scoped hook that applies a translucent/glass-like visual treatment to Android `TextClock` widgets and lock-screen clock text views where the framework exposes them.
- Companion settings screen.
- KernelSU packaging scaffold is included separately.

## Important limitations
This is a buildable starter module, not a finished replacement for Samsung Keyguard.
Samsung's lock screen is tightly coupled to the exact One UI build. Notification stack layout, swipe physics, wallpaper-aware real-time blur, and the complete iOS-style PIN keypad require additional version-specific hooks and testing on the target firmware.
The module deliberately does **not** disable Keyguard, intercept credential verification, collect PINs, spoof biometrics, or replace the trusted Samsung credential path. The real PIN/password/biometric verification remains Samsung's.
The hook is defensive and logs when a target view is not found; Samsung updates may change internal view classes.
