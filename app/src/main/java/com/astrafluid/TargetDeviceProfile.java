package com.astrafluid;
import android.os.Build;
public final class TargetDeviceProfile {
 public static final String DEVICE="PKX110", OS_BUILD="17.0.1.201", BUILD_TAG="CN01";
 private TargetDeviceProfile(){}
 public static boolean matches(){String d=Build.DISPLAY==null?"":Build.DISPLAY;return d.contains(DEVICE)&&d.contains(OS_BUILD)&&d.contains(BUILD_TAG);}
 public static String describe(){return "expectedRetailModel="+DEVICE+"/"+OS_BUILD+"("+BUILD_TAG+"); actualDevice="+Build.DEVICE+"; actualDisplay="+Build.DISPLAY;}
}