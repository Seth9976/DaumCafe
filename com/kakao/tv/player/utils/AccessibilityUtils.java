package com.kakao.tv.player.utils;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.kakao.tv.player.R.string;

public class AccessibilityUtils {
    public AccessibilityUtils() {
        super();
    }

    public static boolean checkAccessibilityEnabled(Context context0) {
        AccessibilityManager accessibilityManager0 = (AccessibilityManager)context0.getSystemService("accessibility");
        return accessibilityManager0.isEnabled() && accessibilityManager0.isTouchExplorationEnabled();
    }

    public static String getAccessibilityButtonDescription(Context context0, int v) {
        return context0.getString(string.content_description_btn_message, new Object[]{context0.getString(v)});
    }

    public static String getAccessibilityButtonDescription(Context context0, String s) {
        return context0.getString(string.content_description_btn_message, new Object[]{s});
    }
}

