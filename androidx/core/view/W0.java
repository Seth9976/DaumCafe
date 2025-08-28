package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;

public abstract class w0 {
    public static int a(View view0) {
        return view0.getScrollIndicators();
    }

    public static void b(View view0, int v) {
        view0.setScrollIndicators(v);
    }

    public static void c(View view0, int v, int v1) {
        view0.setScrollIndicators(v, v1);
    }

    public static K1 getRootWindowInsets(View view0) {
        WindowInsets windowInsets0 = view0.getRootWindowInsets();
        if(windowInsets0 == null) {
            return null;
        }
        K1 k10 = K1.toWindowInsetsCompat(windowInsets0);
        k10.a.p(k10);
        View view1 = view0.getRootView();
        k10.a.d(view1);
        return k10;
    }
}

