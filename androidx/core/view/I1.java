package androidx.core.view;

import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;

public abstract class i1 {
    public static final int FEATURE_ACTION_BAR = 8;
    public static final int FEATURE_ACTION_BAR_OVERLAY = 9;
    public static final int FEATURE_ACTION_MODE_OVERLAY = 10;

    public static S1 getInsetsController(Window window0, View view0) {
        return new S1(window0, view0);
    }

    public static View requireViewById(Window window0, int v) {
        return (View)g1.a(window0, v);
    }

    public static void setDecorFitsSystemWindows(Window window0, boolean z) {
        if(Build.VERSION.SDK_INT >= 30) {
            h1.a(window0, z);
            return;
        }
        View view0 = window0.getDecorView();
        int v = view0.getSystemUiVisibility();
        view0.setSystemUiVisibility((z ? v & 0xFFFFF8FF : v | 0x700));
    }
}

