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
 private static final String CAPSULE="com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView";
 private static final Uri URI=Uri.parse("content://"+SafetyProvider.AUTHORITY);
 public void handleLoadPackage(XC_LoadPackage.LoadPackageParam p){
  if(!PKG.equals(p.packageName)||!PKG.equals(p.processName))return;
  try{XposedHelpers.findAndHookMethod(Application.class,"attach",Context.class,new XC_MethodHook(){
   protected void afterHookedMethod(MethodHookParam param){
    Context c=(Context)param.args[0];
    try{
     Bundle gate=c.getContentResolver().call(URI,SafetyProvider.METHOD_BEGIN,null,null);
     boolean allow=gate!=null&&gate.getBoolean("allow",false);
     XposedBridge.log("[AstraFluid] crash guard allow="+allow+" starts="+(gate==null?-1:gate.getInt("starts",-1)));
     if(!allow)return;
     Bundle cfg=c.getContentResolver().call(URI,SafetyProvider.METHOD_CONFIG,null,null);
     if(cfg==null||!cfg.getBoolean("enabled",false))return;
     float scale=Math.max(0.85f,Math.min(1.25f,cfg.getFloat("width_scale",1.12f)));
     Class<?> capsuleClass=null;
     ClassLoader[] loaders=new ClassLoader[]{c.getClassLoader(),p.classLoader};
     for(ClassLoader loader:loaders){if(loader==null)continue;try{capsuleClass=XposedHelpers.findClass(CAPSULE,loader);break;}catch(Throwable ignored){}}
     if(capsuleClass==null){XposedBridge.log("[AstraFluid] CapsuleView not visible in SystemUI classloaders; visual hook skipped");return;}
     final float widthScale=scale;
     XposedHelpers.findAndHookMethod(capsuleClass,"setCapsuleDrawableWidth",int.class,new XC_MethodHook(){
      protected void beforeHookedMethod(MethodHookParam hp){
       Object v=hp.args[0];if(v instanceof Integer){int base=(Integer)v;hp.args[0]=Math.max(1,Math.round(base*widthScale));}
      }
     });
     XposedBridge.log("[AstraFluid] CapsuleView width hook installed; scale="+widthScale);
     new Handler(Looper.getMainLooper()).postDelayed(()->{try{
      c.getContentResolver().call(URI,SafetyProvider.METHOD_STABLE,null,null);
      XposedBridge.log("[AstraFluid] stable window passed; crash counter reset");
     }catch(Throwable t){XposedBridge.log("[AstraFluid] stable marker failed "+t);}},180000L);
    }catch(Throwable t){XposedBridge.log("[AstraFluid] feature init failed; no further hooks: "+t);}
   }
  });}catch(Throwable t){XposedBridge.log("[AstraFluid] safety bootstrap failed; fail-closed "+t);}
 }
}