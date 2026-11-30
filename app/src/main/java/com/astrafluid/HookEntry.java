package com.astrafluid;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
/** Safe bootstrap. Speculative SystemUI hooks are intentionally disabled in this alpha. */
public final class HookEntry implements IXposedHookLoadPackage {
    private static final String SYSTEM_UI = "com.android.systemui";
    @Override public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!SYSTEM_UI.equals(lpparam.packageName)) return;
        XposedBridge.log("[AstraFluid] bootstrap loaded; process=" + lpparam.processName
            + "; sdk=" + android.os.Build.VERSION.SDK_INT + "; device=" + android.os.Build.DEVICE);
        // Fail closed until exact ColorOS build signatures are verified.
    }
}
