package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import k1.a;
import r0.e;

public final class p1 extends t1 {
    public static final PathInterpolator f;
    public static final a g;
    public static final DecelerateInterpolator h;

    static {
        p1.f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        p1.g = new a();
        p1.h = new DecelerateInterpolator();
    }

    public static void a(View view0, u1 u10) {
        k1 k10 = p1.f(view0);
        if(k10 != null) {
            k10.onEnd(u10);
            if(k10.getDispatchMode() == 0) {
                return;
            }
        }
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                p1.a(((ViewGroup)view0).getChildAt(v), u10);
            }
        }
    }

    public static void b(View view0, u1 u10, WindowInsets windowInsets0, boolean z) {
        k1 k10 = p1.f(view0);
        if(k10 != null) {
            k10.b = windowInsets0;
            if(!z) {
                k10.onPrepare(u10);
                z = k10.getDispatchMode() == 0;
            }
        }
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                p1.b(((ViewGroup)view0).getChildAt(v), u10, windowInsets0, z);
            }
        }
    }

    public static void c(View view0, K1 k10, List list0) {
        k1 k11 = p1.f(view0);
        if(k11 != null) {
            k10 = k11.onProgress(k10, list0);
            if(k11.getDispatchMode() == 0) {
                return;
            }
        }
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                p1.c(((ViewGroup)view0).getChildAt(v), k10, list0);
            }
        }
    }

    public static void d(View view0, u1 u10, j1 j10) {
        k1 k10 = p1.f(view0);
        if(k10 != null) {
            k10.onStart(u10, j10);
            if(k10.getDispatchMode() == 0) {
                return;
            }
        }
        if(view0 instanceof ViewGroup) {
            for(int v = 0; v < ((ViewGroup)view0).getChildCount(); ++v) {
                p1.d(((ViewGroup)view0).getChildAt(v), u10, j10);
            }
        }
    }

    public static WindowInsets e(View view0, WindowInsets windowInsets0) {
        return view0.getTag(e.tag_on_apply_window_listener) == null ? view0.onApplyWindowInsets(windowInsets0) : windowInsets0;
    }

    public static k1 f(View view0) {
        Object object0 = view0.getTag(e.tag_window_insets_animation_callback);
        return object0 instanceof o1 ? ((o1)object0).a : null;
    }
}

