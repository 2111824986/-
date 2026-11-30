package com.astrafluid;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
public final class HookEntry implements IXposedHookLoadPackage {
 private static final String PKG="com.android.systemui";
 private static final Uri URI=Uri.parse("content://"+SafetyProvider.AUTHORITY);
 public void handleLoadPackage(XC_LoadPackage.LoadPackageParam p){
  if(!PKG.equals(p.packageName)||!PKG.equals(p.processName))return;
  try{XposedHelpers.findAndHookMethod(Application.class,"attach",Context.class,new XC_MethodHook(){
   protected void afterHookedMethod(MethodHookParam param){
    Context c=(Context)param.args[0];
    try{
     Bundle b=c.getContentResolver().call(URI,SafetyProvider.METHOD_BEGIN,null,null);
     boolean allow=b!=null&&b.getBoolean("allow",false);
     XposedBridge.log("[AstraFluid] guard allow="+allow+" starts="+(b==null?-1:b.getInt("starts",-1)));
     if(!allow){XposedBridge.log("[AstraFluid] fail-closed: guard blocked module");return;}
     XposedBridge.log("[AstraFluid] "+TargetDeviceProfile.describe()+" profileMatched="+TargetDeviceProfile.matches());
     new Handler(Looper.getMainLooper()).postDelayed(()->{try{
      c.getContentResolver().call(URI,SafetyProvider.METHOD_STABLE,null,null);
      XposedBridge.log("[AstraFluid] stable for 180s; counter reset");
     }catch(Throwable t){XposedBridge.log("[AstraFluid] stable marker failed "+t);}},180000L);
    }catch(Throwable t){XposedBridge.log("[AstraFluid] safety provider unavailable; fail-closed "+t);}
   }
  });}catch(Throwable t){XposedBridge.log("[AstraFluid] safety bootstrap failed; fail-closed "+t);}
  // Visual hooks intentionally absent until ColorOS methods are verified.
 }
}