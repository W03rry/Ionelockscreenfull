package com.liquidglass.ios26;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextClock;
import android.widget.TextView;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class LiquidGlassEntry implements IXposedHookLoadPackage {
    private static final String SYSTEM_UI = "com.android.systemui";
    private static final int GLASS_WHITE = Color.argb(238, 255, 255, 255);

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) {
        if (!SYSTEM_UI.equals(lpparam.packageName)) return;

        try {
            XposedBridge.hookAllMethods(
                TextClock.class,
                "onAttachedToWindow",
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) {
                        if (!(param.thisObject instanceof TextClock)) return;
                        styleClock((TextClock) param.thisObject);
                    }
                }
            );

            XposedBridge.hookAllMethods(
                TextView.class,
                "onAttachedToWindow",
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) {
                        if (!(param.thisObject instanceof TextView)) return;
                        TextView view = (TextView) param.thisObject;
                        CharSequence value = view.getText();
                        if (value == null) return;

                        String text = value.toString();
                        // Conservative heuristic: only style likely clock labels.
                        if (text.matches("(?s).*\\b([01]?\\d|2[0-3]):[0-5]\\d\\b.*")) {
                            styleText(view);
                        }
                    }
                }
            );
            XposedBridge.log("[LiquidGlass-iOS26] SystemUI hooks installed");
        } catch (Throwable t) {
            XposedBridge.log("[LiquidGlass-iOS26] Hook setup failed: " + t);
        }
    }

    private static void styleClock(TextClock clock) {
        try {
            styleText(clock);
            clock.setShadowLayer(18f, 0f, 2f, Color.argb(105, 190, 220, 255));
            clock.setLetterSpacing(-0.035f);
        } catch (Throwable ignored) {}
    }

    private static void styleText(TextView view) {
        try {
            view.setTextColor(GLASS_WHITE);
            view.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
            view.setShadowLayer(14f, 0f, 1f, Color.argb(95, 190, 220, 255));
            view.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        } catch (Throwable ignored) {}
    }
}
