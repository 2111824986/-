package com.astrafluid;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.SeekBar;
import android.content.SharedPreferences;
public final class MainActivity extends Activity {
 private static final String PREFS="settings",KEY_ENABLED="module_enabled";
 private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
 private TextView text(String s,float z){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(0xFF202124);return t;}
 @Override protected void onCreate(Bundle state){
  super.onCreate(state);SharedPreferences prefs=getSharedPreferences(PREFS,MODE_PRIVATE);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(22),dp(26),dp(22),dp(24));
  TextView title=text("AstraFluid",28);title.setTypeface(Typeface.DEFAULT,Typeface.BOLD);root.addView(title);
  TextView sub=text("一加 13T · ColorOS 17.0.1",14);sub.setPadding(0,dp(6),0,dp(22));root.addView(sub);
  Switch enabled=new Switch(this);enabled.setText("启用流体云外观调整");enabled.setTextSize(17);enabled.setChecked(prefs.getBoolean(KEY_ENABLED,false));
  enabled.setOnCheckedChangeListener((v,on)->{prefs.edit().putBoolean(KEY_ENABLED,on).apply();if(on)prefs.edit().putBoolean("guard_disabled",false).putInt("guard_starts",0).remove("guard_reason").apply();});root.addView(enabled);
  TextView widthLabel=text("胶囊宽度：112%",16);widthLabel.setPadding(0,dp(22),0,dp(4));root.addView(widthLabel);
  SeekBar width=new SeekBar(this);width.setMax(40);int initial=Math.round((prefs.getFloat("width_scale",1.12f)-0.85f)*100);width.setProgress(Math.max(0,Math.min(40,initial)));root.addView(width);
  widthLabel.setText("胶囊宽度："+Math.round(85+width.getProgress())+"%");
  width.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
   public void onProgressChanged(SeekBar s,int value,boolean user){int pct=85+value;widthLabel.setText("胶囊宽度："+pct+"%");if(user)prefs.edit().putFloat("width_scale",pct/100f).apply();}
   public void onStartTrackingTouch(SeekBar s){} public void onStopTrackingTouch(SeekBar s){}
  });
  TextView guard=text("防无限重启：连续 5 次 SystemUI 启动未能稳定 3 分钟，自动关闭模块；稳定 3 分钟后计数清零。不会清除系统界面数据。",14);guard.setPadding(0,dp(18),0,dp(18));root.addView(guard);
  root.addView(text("设备："+TargetDeviceProfile.describe(),12));
  TextView note=text("本版首次接入真实 CapsuleView.setCapsuleDrawableWidth 方法，只调整胶囊宽度。若当前系统使用独立插件类加载器而未暴露该类，日志会提示未安装 Hook，不会强行注入。修改后需重启 SystemUI 生效。",14);note.setPadding(0,dp(18),0,dp(18));root.addView(note);
  root.addView(text("LSPosed 作用域仅勾选「系统界面（com.android.systemui）」",14));
  ScrollView scroll=new ScrollView(this);scroll.addView(root);setContentView(scroll);
 }
}