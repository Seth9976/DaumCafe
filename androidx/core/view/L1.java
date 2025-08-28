package androidx.core.view;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.Collections;
import java.util.List;
import x0.f;

public final class l1 implements ValueAnimator.AnimatorUpdateListener {
    public final u1 b;
    public final K1 c;
    public final K1 d;
    public final int e;
    public final View f;

    public l1(u1 u10, K1 k10, K1 k11, int v, View view0) {
        super();
        this.b = u10;
        this.c = k10;
        this.d = k11;
        this.e = v;
        this.f = view0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float f = valueAnimator0.getAnimatedFraction();
        u1 u10 = this.b;
        u10.setFraction(f);
        float f1 = u10.getInterpolatedFraction();
        K1 k10 = this.c;
        x1 x10 = new x1(k10);
        for(int v = 1; v <= 0x100; v <<= 1) {
            if((this.e & v) == 0) {
                x10.setInsets(v, k10.getInsets(v));
            }
            else {
                f f2 = k10.getInsets(v);
                f f3 = this.d.getInsets(v);
                x10.setInsets(v, K1.a(f2, ((int)(((double)(((float)(f2.left - f3.left)) * (1.0f - f1))) + 0.5)), ((int)(((double)(((float)(f2.top - f3.top)) * (1.0f - f1))) + 0.5)), ((int)(((double)(((float)(f2.right - f3.right)) * (1.0f - f1))) + 0.5)), ((int)(((double)(((float)(f2.bottom - f3.bottom)) * (1.0f - f1))) + 0.5))));
            }
        }
        K1 k11 = x10.build();
        List list0 = Collections.singletonList(u10);
        p1.c(this.f, k11, list0);
    }
}

