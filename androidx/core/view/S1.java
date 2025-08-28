package androidx.core.view;

import G0.k;
import android.view.View;
import android.view.WindowInsetsAnimation.Bounds;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import x0.f;

public final class s1 extends t1 {
    public final WindowInsetsAnimation f;

    public s1(WindowInsetsAnimation windowInsetsAnimation0) {
        super(0, null, 0L);
        this.f = windowInsetsAnimation0;
    }

    public static WindowInsetsAnimation.Bounds createPlatformBounds(j1 j10) {
        k.n();
        return q1.g(j10.getLowerBound().toPlatformInsets(), j10.getUpperBound().toPlatformInsets());
    }

    @Override  // androidx.core.view.t1
    public long getDurationMillis() {
        return this.f.getDurationMillis();
    }

    @Override  // androidx.core.view.t1
    public float getFraction() {
        return this.f.getFraction();
    }

    public static f getHigherBounds(WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds0) {
        return f.toCompatInsets(windowInsetsAnimation$Bounds0.getUpperBound());
    }

    @Override  // androidx.core.view.t1
    public float getInterpolatedFraction() {
        return this.f.getInterpolatedFraction();
    }

    @Override  // androidx.core.view.t1
    public Interpolator getInterpolator() {
        return this.f.getInterpolator();
    }

    public static f getLowerBounds(WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds0) {
        return f.toCompatInsets(windowInsetsAnimation$Bounds0.getLowerBound());
    }

    @Override  // androidx.core.view.t1
    public int getTypeMask() {
        return this.f.getTypeMask();
    }

    public static void setCallback(View view0, k1 k10) {
        view0.setWindowInsetsAnimationCallback((k10 == null ? null : new r1(k10)));
    }

    @Override  // androidx.core.view.t1
    public void setFraction(float f) {
        this.f.setFraction(f);
    }
}

