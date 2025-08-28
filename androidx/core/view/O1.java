package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import java.util.Objects;
import x0.f;

public final class o1 implements View.OnApplyWindowInsetsListener {
    public final k1 a;
    public K1 b;

    public o1(View view0, k1 k10) {
        super();
        this.a = k10;
        K1 k11 = G0.getRootWindowInsets(view0);
        this.b = k11 == null ? null : new x1(k11).build();
    }

    @Override  // android.view.View$OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view0, WindowInsets windowInsets0) {
        DecelerateInterpolator decelerateInterpolator0;
        if(!view0.isLaidOut()) {
            this.b = K1.toWindowInsetsCompat(windowInsets0, view0);
            return p1.e(view0, windowInsets0);
        }
        K1 k10 = K1.toWindowInsetsCompat(windowInsets0, view0);
        if(this.b == null) {
            this.b = G0.getRootWindowInsets(view0);
        }
        if(this.b == null) {
            this.b = k10;
            return p1.e(view0, windowInsets0);
        }
        k1 k11 = p1.f(view0);
        if(k11 != null && Objects.equals(k11.b, windowInsets0)) {
            return p1.e(view0, windowInsets0);
        }
        K1 k12 = this.b;
        int v = 0;
        for(int v1 = 1; v1 <= 0x100; v1 <<= 1) {
            if(!k10.getInsets(v1).equals(k12.getInsets(v1))) {
                v |= v1;
            }
        }
        if(v == 0) {
            return p1.e(view0, windowInsets0);
        }
        K1 k13 = this.b;
        if((v & 8) == 0) {
            decelerateInterpolator0 = p1.h;
        }
        else {
            f f0 = k10.getInsets(8);
            f f1 = k13.getInsets(8);
            decelerateInterpolator0 = f0.bottom > f1.bottom ? p1.f : p1.g;
        }
        u1 u10 = new u1(v, decelerateInterpolator0, 0xA0L);
        u10.setFraction(0.0f);
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(u10.getDurationMillis());
        f f2 = k10.getInsets(v);
        f f3 = k13.getInsets(v);
        j1 j10 = new j1(f.of(Math.min(f2.left, f3.left), Math.min(f2.top, f3.top), Math.min(f2.right, f3.right), Math.min(f2.bottom, f3.bottom)), f.of(Math.max(f2.left, f3.left), Math.max(f2.top, f3.top), Math.max(f2.right, f3.right), Math.max(f2.bottom, f3.bottom)));
        p1.b(view0, u10, windowInsets0, false);
        valueAnimator0.addUpdateListener(new l1(u10, k10, k13, v, view0));
        valueAnimator0.addListener(new m1(view0, u10));
        e0.add(view0, new n1(view0, u10, j10, valueAnimator0));
        this.b = k10;
        return p1.e(view0, windowInsets0);
    }
}

