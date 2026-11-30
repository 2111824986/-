package com.astrafluid;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
public final class SafetyProvider extends ContentProvider {
 public static final String AUTHORITY="com.astrafluid.safety", METHOD_BEGIN="begin", METHOD_STABLE="stable", METHOD_CONFIG="config";
 private SharedPreferences prefs(){return getContext().getSharedPreferences("settings",android.content.Context.MODE_PRIVATE);}
 @Override public boolean onCreate(){return true;}
 @Override public Bundle call(String method,String arg,Bundle extras){
  Bundle b=new Bundle();
  if(Binder.getCallingUid()!=Process.SYSTEM_UID){b.putBoolean("allow",false);return b;}
  SharedPreferences p=prefs();
  synchronized(SafetyProvider.class){
   if(METHOD_CONFIG.equals(method)){b.putBoolean("enabled",p.getBoolean("module_enabled",false));b.putFloat("width_scale",p.getFloat("width_scale",1.12f));return b;}
   if(METHOD_BEGIN.equals(method)){
    if(!p.getBoolean("module_enabled",false)||p.getBoolean("guard_disabled",false)){b.putBoolean("allow",false);b.putInt("starts",p.getInt("guard_starts",0));return b;}
    int n=p.getInt("guard_starts",0)+1;boolean allow=n<5;
    SharedPreferences.Editor e=p.edit().putInt("guard_starts",n);
    if(!allow)e.putBoolean("module_enabled",false).putBoolean("guard_disabled",true).putString("guard_reason","连续 5 次 SystemUI 启动未能稳定运行，已自动关闭 AstraFluid");
    e.apply();b.putBoolean("allow",allow);b.putInt("starts",n);return b;
   }
   if(METHOD_STABLE.equals(method)){p.edit().putInt("guard_starts",0).apply();b.putBoolean("ok",true);}
  }return b;
 }
 @Override public Cursor query(Uri u,String[] p,String s,String[] a,String o){return null;}
 @Override public String getType(Uri u){return null;}
 @Override public Uri insert(Uri u,ContentValues v){return null;}
 @Override public int delete(Uri u,String s,String[] a){return 0;}
 @Override public int update(Uri u,ContentValues v,String s,String[] a){return 0;}
}