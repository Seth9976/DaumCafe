package androidx.core.view;

import android.os.Build.VERSION;
import x0.f;

public final class x1 {
    public final B1 a;

    public x1() {
        super();
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            this.a = new A1();
            return;
        }
        if(v >= 29) {
            this.a = new z1();
            return;
        }
        this.a = new y1();
    }

    public x1(K1 k10) {
        super();
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            this.a = new A1(k10);
            return;
        }
        if(v >= 29) {
            this.a = new z1(k10);
            return;
        }
        this.a = new y1(k10);
    }

    public K1 build() {
        return this.a.b();
    }

    public x1 setDisplayCutout(v v0) {
        this.a.c(v0);
        return this;
    }

    public x1 setInsets(int v, f f0) {
        this.a.d(v, f0);
        return this;
    }

    public x1 setInsetsIgnoringVisibility(int v, f f0) {
        this.a.e(v, f0);
        return this;
    }

    @Deprecated
    public x1 setMandatorySystemGestureInsets(f f0) {
        this.a.f(f0);
        return this;
    }

    @Deprecated
    public x1 setStableInsets(f f0) {
        this.a.g(f0);
        return this;
    }

    @Deprecated
    public x1 setSystemGestureInsets(f f0) {
        this.a.h(f0);
        return this;
    }

    @Deprecated
    public x1 setSystemWindowInsets(f f0) {
        this.a.i(f0);
        return this;
    }

    @Deprecated
    public x1 setTappableElementInsets(f f0) {
        this.a.j(f0);
        return this;
    }

    public x1 setVisible(int v, boolean z) {
        this.a.k(v, z);
        return this;
    }
}

