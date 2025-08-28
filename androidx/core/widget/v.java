package androidx.core.widget;

import android.widget.PopupWindow;

public abstract class v {
    public static boolean a(PopupWindow popupWindow0) {
        return popupWindow0.getOverlapAnchor();
    }

    public static int b(PopupWindow popupWindow0) {
        return popupWindow0.getWindowLayoutType();
    }

    public static void c(PopupWindow popupWindow0, boolean z) {
        popupWindow0.setOverlapAnchor(z);
    }

    public static void d(PopupWindow popupWindow0, int v) {
        popupWindow0.setWindowLayoutType(v);
    }
}

