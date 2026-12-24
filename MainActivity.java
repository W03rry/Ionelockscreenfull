package com.liquidglass.ios26;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView label(String text, float size) {
        TextView v = new TextView(this);
        v.setText(text);
        v.setTextSize(size);
        v.setTextColor(Color.WHITE);
        return v;
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(17, 24, 40));
        getWindow().setNavigationBarColor(Color.rgb(17, 24, 40));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(36), dp(24), dp(24));
        root.setBackgroundColor(Color.rgb(17, 24, 40));

        TextView title = label("Liquid Glass", 30);
        title.setTypeface(android.graphics.Typeface.create("sans-serif-light", 0));
        root.addView(title);

        TextView subtitle = label("iOS 26 Lock Screen • Samsung A26", 14);
        subtitle.setAlpha(.75f);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = dp(6);
        root.addView(subtitle, sp);

        TextView preview = label("09:41", 72);
        preview.setGravity(Gravity.CENTER);
        preview.setShadowLayer(18, 0, 2, 0x6699CCFF);
        GradientDrawable glass = new GradientDrawable();
        glass.setColor(0x33FFFFFF);
        glass.setCornerRadius(dp(30));
        glass.setStroke(dp(1), 0x66FFFFFF);
        preview.setBackground(glass);
        preview.setPadding(dp(12), dp(28), dp(12), dp(28));
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1, -2);
        pp.topMargin = dp(42);
        root.addView(preview, pp);

        TextView info = label(
            "LSPosed module prototype\\n\\n" +
            "1. Enable this module in LSPosed.\\n" +
            "2. Add System UI (com.android.systemui) to Scope.\\n" +
            "3. Reboot.\\n\\n" +
            "The current hook styles exposed lock-screen clock views. " +
            "Full notification-stack and gesture integration needs testing against your exact One UI build.\\n\\n" +
            "Samsung Keyguard remains responsible for PIN, password and biometrics.",
            15
        );
        info.setLineSpacing(dp(5), 1f);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1, -2);
        ip.topMargin = dp(30);
        root.addView(info, ip);

        setContentView(root);
    }
}
