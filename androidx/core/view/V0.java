package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets;
import r0.e;

public abstract class v0 {
    public static void a(WindowInsets windowInsets0, View view0) {
        View.OnApplyWindowInsetsListener view$OnApplyWindowInsetsListener0 = (View.OnApplyWindowInsetsListener)view0.getTag(e.tag_window_insets_animation_callback);
        if(view$OnApplyWindowInsetsListener0 != null) {
            view$OnApplyWindowInsetsListener0.onApplyWindowInsets(view0, windowInsets0);
        }
    }

    public static K1 b(View view0, K1 k10, Rect rect0) {
        WindowInsets windowInsets0 = k10.toWindowInsets();
        if(windowInsets0 != null) {
            return K1.toWindowInsetsCompat(view0.computeSystemWindowInsets(windowInsets0, rect0), view0);
        }
        rect0.setEmpty();
        return k10;
    }

    public static boolean c(View view0, float f, float f1, boolean z) {
        return view0.dispatchNestedFling(f, f1, z);
    }

    public static boolean d(View view0, float f, float f1) {
        return view0.dispatchNestedPreFling(f, f1);
    }

    public static boolean e(View view0, int v, int v1, int[] arr_v, int[] arr_v1) {
        return view0.dispatchNestedPreScroll(v, v1, arr_v, arr_v1);
    }

    public static boolean f(View view0, int v, int v1, int v2, int v3, int[] arr_v) {
        return view0.dispatchNestedScroll(v, v1, v2, v3, arr_v);
    }

    public static ColorStateList g(View view0) {
        return view0.getBackgroundTintList();
    }

    public static K1 getRootWindowInsets(View view0) {
        return w1.getRootWindowInsets(view0);
    }

    public static PorterDuff.Mode h(View view0) {
        return view0.getBackgroundTintMode();
    }

    public static float i(View view0) {
        return view0.getElevation();
    }

    public static String j(View view0) {
        return view0.getTransitionName();
    }

    public static float k(View view0) {
        return view0.getTranslationZ();
    }

    public static float l(View view0) {
        return view0.getZ();
    }

    public static boolean m(View view0) {
        return view0.hasNestedScrollingParent();
    }

    public static boolean n(View view0) {
        return view0.isImportantForAccessibility();
    }

    public static boolean o(View view0) {
        return view0.isNestedScrollingEnabled();
    }

    public static void p(View view0, ColorStateList colorStateList0) {
        view0.setBackgroundTintList(colorStateList0);
    }

    public static void q(View view0, PorterDuff.Mode porterDuff$Mode0) {
        view0.setBackgroundTintMode(porterDuff$Mode0);
    }

    public static void r(View view0, float f) {
        view0.setElevation(f);
    }

    public static void s(View view0, boolean z) {
        view0.setNestedScrollingEnabled(z);
    }

    public static void t(View view0, b0 b00) {
        if(Build.VERSION.SDK_INT < 30) {
            view0.setTag(e.tag_on_apply_window_listener, b00);
        }
        if(b00 == null) {
            view0.setOnApplyWindowInsetsListener(((View.OnApplyWindowInsetsListener)view0.getTag(e.tag_window_insets_animation_callback)));
            return;
        }
        view0.setOnApplyWindowInsetsListener(new u0(view0, b00));
    }

    public static void u(View view0, String s) {
        view0.setTransitionName(s);
    }

    public static void v(View view0, float f) {
        view0.setTranslationZ(f);
    }

    public static void w(View view0, float f) {
        view0.setZ(f);
    }

    public static boolean x(View view0, int v) {
        return view0.startNestedScroll(v);
    }

    public static void y(View view0) {
        view0.stopNestedScroll();
    }
}

