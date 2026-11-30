package com.astrafluid;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * AstraFluid bootstrap for SystemUI.
 * This alpha only checks the device profile and logs diagnostics.
 * No visual or behavioral hooks are enabled until target methods are verified.
 */
public final class HookEntry implements IXposedHookLoadPackage {
    private static final String SYSTEM_UI = "com.android.systemui";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!SYSTEM_UI.equals(lpparam.packageName)) return;

        boolean supported = TargetDeviceProfile.matches();
        XposedBridge.log("[AstraFluid] SystemUI bootstrap; profileMatched=" + supported
                + "; " + TargetDeviceProfile.describe()
                + "; sdk=" + android.os.Build.VERSION.SDK_INT
                + "; process=" + lpparam.processName);

        // Fail closed: the module currently installs no SystemUI hooks.
        // Add narrow hooks only after inspecting the exact ColorOS 17.0.1.201 classes.
    }
}
