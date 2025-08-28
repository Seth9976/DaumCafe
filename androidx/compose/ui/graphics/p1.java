package androidx.compose.ui.graphics;

import O.i;
import T1.a;
import android.graphics.RenderEffect;

public final class p1 {
    public static final p1 INSTANCE;

    static {
        p1.INSTANCE = new p1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final RenderEffect createBlurEffect-8A-3gB4(n1 n10, float f, float f1, int v) {
        return n10 == null ? a.f(f, f1, E.toAndroidTileMode-0vamqd0(v)) : a.e(f, f1, n10.asAndroidRenderEffect(), E.toAndroidTileMode-0vamqd0(v));
    }

    public final RenderEffect createOffsetEffect-Uv8p0NA(n1 n10, long v) {
        return n10 == null ? a.c(i.getX-impl(v), i.getY-impl(v)) : a.d(i.getX-impl(v), i.getY-impl(v), n10.asAndroidRenderEffect());
    }
}

