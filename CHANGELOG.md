# Changelog

## 1.1.0 (unreleased)

- **The Canopy API now lives in this package** (CONSOLIDATION W2-4, rules R1 and R2). The module
  is `DeviceInfo` (was `Native.DeviceInfo` in canopy/native 0.1.0, which no longer exposes it as of 0.2.0).
  Same functions, types and wire contract.
- `DeviceInfoModule.java` completes every call through the host runtime's `com.canopyhost.ModuleReply`
  (CONSOLIDATION W2-3); its private resolve/reject copies are gone. No wire change.
- Added `tests/Test/DeviceInfo.can` (device-free contract tests on `Native.Testing.Host`) and the
  `canopy/test` test dependency. Depends on canopy/native 0.2.0 or later.
- Migration: depend on `canopy/device-info` and replace `import Native.DeviceInfo` with `import DeviceInfo`
  (`Native.DeviceInfo.info` becomes `DeviceInfo.info`).
