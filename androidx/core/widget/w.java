package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

public abstract class w {
    public static boolean getOverlapAnchor(PopupWindow popupWindow0) {
        return v.a(popupWindow0);
    }

    public static int getWindowLayoutType(PopupWindow popupWindow0) {
        return v.b(popupWindow0);
    }

    public static void setOverlapAnchor(PopupWindow popupWindow0, boolean z) {
        v.c(popupWindow0, z);
    }

    public static void setWindowLayoutType(PopupWindow popupWindow0, int v) {
        v.d(popupWindow0, v);
    }

    public static void showAsDropDown(PopupWindow popupWindow0, View view0, int v, int v1, int v2) {
        popupWindow0.showAsDropDown(view0, v, v1, v2);
    }
}

