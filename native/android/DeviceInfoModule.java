// DeviceInfoModule.java — the Android module behind canopy/device-info (module "DeviceInfo").
//
// A JniModule("DeviceInfo") capability: __canopy_call("DeviceInfo", method, …)
// routes to invoke() here. canopy-native autolinks it from this package's native.json. Reads static
// android.os.Build facts — no permission, no I/O — so it resolves SYNCHRONOUSLY inside invoke
// (no thread hop). Wire contract (must match src/DeviceInfo.can):
//   info {} -> {model, manufacturer, systemVersion, sdkInt}
package com.canopyhost.modules;

import com.canopyhost.ModuleReply;

import org.json.JSONObject;

public final class DeviceInfoModule {

  public static void invoke(String method, String argsJson, String callId) {
    try {
      JSONObject args = new JSONObject(argsJson == null || argsJson.isEmpty() ? "{}" : argsJson);
      switch (method) {
        case "info": {
          JSONObject out = new JSONObject();
          out.put("model", str(android.os.Build.MODEL));
          out.put("manufacturer", str(android.os.Build.MANUFACTURER));
          out.put("systemVersion", str(android.os.Build.VERSION.RELEASE));
          out.put("sdkInt", android.os.Build.VERSION.SDK_INT);
          ModuleReply.ok(callId, out.toString());
          break;
        }
        default:
          ModuleReply.err(callId, "module_not_found", "DeviceInfo." + method);
      }
    } catch (Throwable t) {
      ModuleReply.err(callId, t);
    }
  }

  private static String str(String s) {
    return s == null ? "" : s;
  }

  private DeviceInfoModule() {}
}
