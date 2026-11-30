# AstraFluid
Standalone experimental LSPosed module for OnePlus 13T (PKX110), ColorOS 17.0.1.

## Alpha scope
- LSPosed entry point and SystemUI scope metadata.
- Safe bootstrap logging only; no speculative SystemUI hooks enabled.
- GitHub Actions builds a debug APK and uploads it as an Actions artifact.

## Build
JDK 17, Android SDK 35, Gradle 8.9, Android Gradle Plugin 8.7.3.

## Status
This is a buildable module skeleton, not the finished iPhone-style status bar / Dynamic Island implementation. Exact ColorOS SystemUI classes and method signatures must be verified before enabling narrow guarded hooks. Device validation remains required.

If SystemUI becomes unstable during future testing, disable AstraFluid in LSPosed and reboot.
