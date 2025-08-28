package androidx.core.view;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.util.l;
import x0.f;

public final class K1 {
    public static final K1 CONSUMED;
    public final H1 a;

    static {
        if(Build.VERSION.SDK_INT >= 30) {
            K1.CONSUMED = G1.q;
            return;
        }
        K1.CONSUMED = H1.b;
    }

    public K1(WindowInsets windowInsets0) {
        super();
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            this.a = new G1(this, windowInsets0);
            return;
        }
        if(v >= 29) {
            this.a = new F1(this, windowInsets0);
            return;
        }
        this.a = new E1(this, windowInsets0);
    }

    public K1(K1 k10) {
        super();
        if(k10 != null) {
            H1 h10 = k10.a;
            int v = Build.VERSION.SDK_INT;
            if(v >= 30 && h10 instanceof G1) {
                this.a = new G1(this, ((G1)h10));
            }
            else if(v >= 29 && h10 instanceof F1) {
                this.a = new F1(this, ((F1)h10));
            }
            else if(h10 instanceof E1) {
                this.a = new E1(this, ((E1)h10));
            }
            else if(h10 instanceof D1) {
                this.a = new D1(this, ((D1)h10));
            }
            else if(h10 instanceof C1) {
                this.a = new C1(this, ((C1)h10));
            }
            else {
                this.a = new H1(this);
            }
            h10.e(this);
            return;
        }
        this.a = new H1(this);
    }

    public static f a(f f0, int v, int v1, int v2, int v3) {
        int v4 = Math.max(0, f0.left - v);
        int v5 = Math.max(0, f0.top - v1);
        int v6 = Math.max(0, f0.right - v2);
        int v7 = Math.max(0, f0.bottom - v3);
        return v4 != v || v5 != v1 || v6 != v2 || v7 != v3 ? f.of(v4, v5, v6, v7) : f0;
    }

    @Deprecated
    public K1 consumeDisplayCutout() {
        return this.a.a();
    }

    @Deprecated
    public K1 consumeStableInsets() {
        return this.a.b();
    }

    @Deprecated
    public K1 consumeSystemWindowInsets() {
        return this.a.c();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof K1 ? androidx.core.util.f.equals(this.a, ((K1)object0).a) : false;
    }

    public v getDisplayCutout() {
        return this.a.f();
    }

    public f getInsets(int v) {
        return this.a.getInsets(v);
    }

    public f getInsetsIgnoringVisibility(int v) {
        return this.a.getInsetsIgnoringVisibility(v);
    }

    @Deprecated
    public f getMandatorySystemGestureInsets() {
        return this.a.g();
    }

    @Deprecated
    public int getStableInsetBottom() {
        return this.a.h().bottom;
    }

    @Deprecated
    public int getStableInsetLeft() {
        return this.a.h().left;
    }

    @Deprecated
    public int getStableInsetRight() {
        return this.a.h().right;
    }

    @Deprecated
    public int getStableInsetTop() {
        return this.a.h().top;
    }

    @Deprecated
    public f getStableInsets() {
        return this.a.h();
    }

    @Deprecated
    public f getSystemGestureInsets() {
        return this.a.i();
    }

    @Deprecated
    public int getSystemWindowInsetBottom() {
        return this.a.j().bottom;
    }

    @Deprecated
    public int getSystemWindowInsetLeft() {
        return this.a.j().left;
    }

    @Deprecated
    public int getSystemWindowInsetRight() {
        return this.a.j().right;
    }

    @Deprecated
    public int getSystemWindowInsetTop() {
        return this.a.j().top;
    }

    @Deprecated
    public f getSystemWindowInsets() {
        return this.a.j();
    }

    @Deprecated
    public f getTappableElementInsets() {
        return this.a.k();
    }

    // 去混淆评级： 低(20)
    public boolean hasInsets() {
        return !this.getInsets(-1).equals(f.NONE) || !this.getInsetsIgnoringVisibility(-9).equals(f.NONE) || this.getDisplayCutout() != null;
    }

    @Deprecated
    public boolean hasStableInsets() {
        return !this.a.h().equals(f.NONE);
    }

    @Deprecated
    public boolean hasSystemWindowInsets() {
        return !this.a.j().equals(f.NONE);
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    public K1 inset(int v, int v1, int v2, int v3) {
        return this.a.l(v, v1, v2, v3);
    }

    public K1 inset(f f0) {
        return this.inset(f0.left, f0.top, f0.right, f0.bottom);
    }

    public boolean isConsumed() {
        return this.a.m();
    }

    public boolean isRound() {
        return this.a.n();
    }

    public boolean isVisible(int v) {
        return this.a.isVisible(v);
    }

    @Deprecated
    public K1 replaceSystemWindowInsets(int v, int v1, int v2, int v3) {
        return new x1(this).setSystemWindowInsets(f.of(v, v1, v2, v3)).build();
    }

    @Deprecated
    public K1 replaceSystemWindowInsets(Rect rect0) {
        return new x1(this).setSystemWindowInsets(f.of(rect0)).build();
    }

    // 去混淆评级： 低(20)
    public WindowInsets toWindowInsets() {
        return this.a instanceof C1 ? ((C1)this.a).c : null;
    }

    public static K1 toWindowInsetsCompat(WindowInsets windowInsets0) {
        return K1.toWindowInsetsCompat(windowInsets0, null);
    }

    public static K1 toWindowInsetsCompat(WindowInsets windowInsets0, View view0) {
        K1 k10 = new K1(((WindowInsets)l.checkNotNull(windowInsets0)));
        if(view0 != null && view0.isAttachedToWindow()) {
            K1 k11 = G0.getRootWindowInsets(view0);
            k10.a.p(k11);
            View view1 = view0.getRootView();
            k10.a.d(view1);
        }
        return k10;
    }
}

