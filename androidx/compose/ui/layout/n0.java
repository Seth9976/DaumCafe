package androidx.compose.ui.layout;

import U7.l;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import g0.A;
import g0.B;
import g0.c;
import g0.u;
import g0.v;

public abstract class N0 implements r0 {
    public static final int $stable = 8;
    public int b;
    public int c;
    public long d;
    public long e;
    public long f;

    public N0() {
        super();
        this.d = B.IntSize(0, 0);
        this.e = O0.access$getDefaultConstraints$p();
        this.f = u.Companion.getZero-nOcc-ac();
    }

    public final void b() {
        this.b = Z7.B.coerceIn(A.getWidth-impl(this.d), c.getMinWidth-impl(this.e), c.getMaxWidth-impl(this.e));
        this.c = Z7.B.coerceIn(A.getHeight-impl(this.d), c.getMinHeight-impl(this.e), c.getMaxHeight-impl(this.e));
        this.f = v.IntOffset((this.b - A.getWidth-impl(this.d)) / 2, (this.c - A.getHeight-impl(this.d)) / 2);
    }

    public abstract void c(long arg1, float arg2, l arg3);

    public void d(long v, float f, GraphicsLayer graphicsLayer0) {
        this.c(v, f, null);
    }

    public final void e(long v) {
        if(!A.equals-impl0(this.d, v)) {
            this.d = v;
            this.b();
        }
    }

    public final void f(long v) {
        if(!c.equals-impl0(this.e, v)) {
            this.e = v;
            this.b();
        }
    }

    @Override  // androidx.compose.ui.layout.r0
    public abstract int get(b arg1);

    public final int getHeight() {
        return this.c;
    }

    @Override  // androidx.compose.ui.layout.r0
    public int getMeasuredHeight() {
        return A.getHeight-impl(this.d);
    }

    @Override  // androidx.compose.ui.layout.r0
    public int getMeasuredWidth() {
        return A.getWidth-impl(this.d);
    }

    @Override  // androidx.compose.ui.layout.r0
    public Object getParentData() {
        return r0.super.getParentData();
    }

    public final int getWidth() {
        return this.b;
    }
}

