package androidx.core.view;

import G0.k;
import android.os.Build.VERSION;
import android.view.animation.Interpolator;

public final class u1 {
    public t1 a;

    public u1(int v, Interpolator interpolator0, long v1) {
        super();
        if(Build.VERSION.SDK_INT >= 30) {
            this.a = new s1(k.h(v, interpolator0, v1));
            return;
        }
        this.a = new p1(v, interpolator0, v1);  // 初始化器: Landroidx/core/view/t1;-><init>(ILandroid/view/animation/Interpolator;J)V
    }

    public float getAlpha() {
        return this.a.getAlpha();
    }

    public long getDurationMillis() {
        return this.a.getDurationMillis();
    }

    public float getFraction() {
        return this.a.getFraction();
    }

    public float getInterpolatedFraction() {
        return this.a.getInterpolatedFraction();
    }

    public Interpolator getInterpolator() {
        return this.a.getInterpolator();
    }

    public int getTypeMask() {
        return this.a.getTypeMask();
    }

    public void setAlpha(float f) {
        this.a.setAlpha(f);
    }

    public void setFraction(float f) {
        this.a.setFraction(f);
    }
}

