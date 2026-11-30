package com.astrafluid;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.content.SharedPreferences;

public final class MainActivity extends Activity {
    private static final String PREFS = "settings";
    private static final String KEY_ENABLED = "module_enabled";

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, float size) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(0xFF202124);
        return v;
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(22), dp(26), dp(22), dp(24));

        TextView title = text("AstraFluid", 28);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        content.addView(title);

        TextView subtitle = text("一加 13T · ColorOS 17.0.1", 14);
        subtitle.setPadding(0, dp(6), 0, dp(22));
        content.addView(subtitle);

        Switch toggle = new Switch(this);
        toggle.setText("启用 AstraFluid 模块");
        toggle.setTextSize(17);
        toggle.setChecked(prefs.getBoolean(KEY_ENABLED, false));
        toggle.setOnCheckedChangeListener((button, checked) ->
                prefs.edit().putBoolean(KEY_ENABLED, checked).apply());
        content.addView(toggle);

        TextView hint = text("此开关只控制 AstraFluid 自身功能。LSPosed 中仍需单独启用模块，并在作用域里勾选「系统界面（com.android.systemui）」。", 14);
        hint.setPadding(0, dp(14), 0, dp(22));
        content.addView(hint);

        content.addView(text("设备匹配信息", 18));
        TextView device = text(TargetDeviceProfile.describe(), 13);
        device.setPadding(0, dp(8), 0, dp(18));
        content.addView(device);

        content.addView(text("当前功能状态", 18));
        TextView status = text("安全测试阶段：目前尚未安装流体云视觉 Hook。防无限重启保护已加入：5 次 SystemUI 启动未能稳定 3 分钟将自动关闭模块；稳定运行 3 分钟后计数清零。不会清除系统界面数据。", 14);
        status.setPadding(0, dp(8), 0, dp(18));
        content.addView(status);

        TextView scope = text("LSPosed 设置步骤\n1. 在 LSPosed 中启用 AstraFluid\n2. 打开作用域\n3. 勾选「系统界面」\n4. 强制停止系统界面或重启后验证", 14);
        content.addView(scope);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(content);
        setContentView(scroll);
    }
}
