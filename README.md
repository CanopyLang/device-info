# canopy/device-info

Read static device facts: model, manufacturer, OS version and the Android SDK level (on iOS, the major iOS version, e.g. 17). No permission is needed.

Under CONSOLIDATION rule R1 (`canopy/native/plans/CONSOLIDATION.md`) the package owns every part
of the capability:

| Part | File |
|---|---|
| Canopy API | `src/DeviceInfo.can` (module `DeviceInfo`) |
| Android impl | `native/android/DeviceInfoModule.java` |
| iOS impl | `native/ios/CanopyDeviceInfoModule.mm` ([MAC-VALIDATE]: not compiled on a Mac yet) |
| Autolink manifest | `native.json` (module `DeviceInfo`, kind `jni`) |

## Usage

Add `canopy/device-info` to the app's dependencies and import the module:

```elm
import DeviceInfo
import Task

Task.attempt GotDeviceInfo DeviceInfo.info
```

`canopy-native` finds the package in the dependency graph, adds its `native/android` and
`native/ios` sources to the app build and generates the `registerModule("DeviceInfo")` call. No edits to
`canopy/native` or the host shell are needed. Without the native module linked (a web build) the
call fails with `Native.Module.ModuleNotFound "DeviceInfo"`.

## Wire contract

| Method | Args | Reply |
|---|---|---|
| `info` | `{}` | `{"model": String, "manufacturer": String, "systemVersion": String, "sdkInt": Int}` |

Errors use the shared `{"code", "message"}` shape (`com.canopyhost.ModuleReply`), which
`Native.Module` reports as `Rejected "code:message"`.

## Tests

```sh
canopy test tests/
```

`Native.Testing.Host` (canopy/native) stands in for the host dispatcher: the tests check the
module and method names, the args JSON, the reply decoding, a rejection and the
`ModuleNotFound` failure.
