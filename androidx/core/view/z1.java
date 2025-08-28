package androidx.core.view;

import android.graphics.Insets;
import android.view.WindowInsets.Builder;
import android.view.WindowInsets;
import androidx.compose.ui.platform.f1;
import x0.f;

public class z1 extends B1 {
    public final WindowInsets.Builder c;

    public z1() {
        super();
        this.c = f1.e();
    }

    public z1(K1 k10) {
        super(k10);
        WindowInsets windowInsets0 = k10.toWindowInsets();
        this.c = windowInsets0 == null ? f1.e() : f1.f(windowInsets0);
    }

    @Override  // androidx.core.view.B1
    public K1 b() {
        this.a();
        K1 k10 = K1.toWindowInsetsCompat(this.c.build());
        k10.a.setOverriddenInsets(this.b);
        return k10;
    }

    @Override  // androidx.core.view.B1
    public void c(v v0) {
        this.c.setDisplayCutout((v0 == null ? null : v0.a));
    }

    @Override  // androidx.core.view.B1
    public void f(f f0) {
        Insets insets0 = f0.toPlatformInsets();
        this.c.setMandatorySystemGestureInsets(insets0);
    }

    @Override  // androidx.core.view.B1
    public void g(f f0) {
        Insets insets0 = f0.toPlatformInsets();
        this.c.setStableInsets(insets0);
    }

    @Override  // androidx.core.view.B1
    public void h(f f0) {
        Insets insets0 = f0.toPlatformInsets();
        this.c.setSystemGestureInsets(insets0);
    }

    @Override  // androidx.core.view.B1
    public void i(f f0) {
        Insets insets0 = f0.toPlatformInsets();
        this.c.setSystemWindowInsets(insets0);
    }

    @Override  // androidx.core.view.B1
    public void j(f f0) {
        Insets insets0 = f0.toPlatformInsets();
        this.c.setTappableElementInsets(insets0);
    }
}

