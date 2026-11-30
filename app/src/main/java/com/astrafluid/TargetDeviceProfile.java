package com.astrafluid;

import android.os.Build;

/**
 * Exact target profile captured from the user's About Phone screen.
 * This profile is diagnostic only until SystemUI method signatures are verified.
 */
public final class TargetDeviceProfile {
    public static final String DEVICE = "PKX110";
    public static final String OS_BUILD = "17.0.1.201";
    public static final String BUILD_TAG = "CN01C30P01";

    private TargetDeviceProfile() {}

    public static boolean matches() {
        return DEVICE.equals(Build.DEVICE)
                && Build.DISPLAY != null
                && Build.DISPLAY.contains(OS_BUILD)
                && Build.DISPLAY.contains(BUILD_TAG);
    }

    public static String describe() {
        return "expected=" + DEVICE + "/" + OS_BUILD + "(" + BUILD_TAG + ")"
                + "; actualDevice=" + Build.DEVICE
                + "; actualDisplay=" + Build.DISPLAY;
    }
}
