package com.astrafluid;

import android.content.SharedPreferences;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XSharedPreferences;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * Safe SystemUI bootstrap. No visual hooks are installed in this build.
 */
public final class HookEntry implements IXposedHookLoadPackage {
    private static final String SYSTEM_UI = "com.android.systemui";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!SYSTEM_UI.equals(lpparam.packageName)) return;

        boolean enabled = false;
        try {
            XSharedPreferences prefs = new XSharedPreferences("com.astrafluid", "settings");
            prefs.reload();
            enabled = prefs.getBoolean("module_enabled", false);
        } catch (Throwable t) {
            XposedBridge.log("[AstraFluid] Cannot read settings; fail-closed: " + t);
        }

        boolean supported = TargetDeviceProfile.matches();
        XposedBridge.log("[AstraFluid] SystemUI bootstrap; enabled=" + enabled
                + "; profileMatched=" + supported
                + "; " + TargetDeviceProfile.describe()
                + "; sdk=" + android.os.Build.VERSION.SDK_INT
                + "; process=" + lpparam.processName);

        // No SystemUI hooks are active yet. Keep this entry fail-closed until
        // ColorOS target classes and method signatures are verified.
    }
}
