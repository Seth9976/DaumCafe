package androidx.core.view;

import android.view.animation.Interpolator;

public abstract class t1 {
    public final int a;
    public float b;
    public final Interpolator c;
    public final long d;
    public float e;

    public t1(int v, Interpolator interpolator0, long v1) {
        super();
        this.a = v;
        this.c = interpolator0;
        this.d = v1;
    }

    public float getAlpha() {
        return this.e;
    }

    public long getDurationMillis() {
        return this.d;
    }

    public float getFraction() {
        return this.b;
    }

    public float getInterpolatedFraction() {
        return this.c == null ? this.b : this.c.getInterpolation(this.b);
    }

    public Interpolator getInterpolator() {
        return this.c;
    }

    public int getTypeMask() {
        return this.a;
    }

    public void setAlpha(float f) {
        this.e = f;
    }

    public void setFraction(float f) {
        this.b = f;
    }
}

