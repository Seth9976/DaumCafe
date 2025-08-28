package androidx.core.widget;

import android.view.animation.AnimationUtils;

public final class a {
    public int a;
    public int b;
    public float c;
    public float d;
    public long e;
    public long f;
    public int g;
    public int h;
    public long i;
    public float j;
    public int k;

    public final float a(long v) {
        long v1 = this.e;
        if(Long.compare(v, v1) < 0) {
            return 0.0f;
        }
        return Long.compare(this.i, 0L) < 0 || v < this.i ? c.b(((float)(v - v1)) / ((float)this.a), 0.0f, 1.0f) * 0.5f : c.b(((float)(v - this.i)) / ((float)this.k), 0.0f, 1.0f) * this.j + (1.0f - this.j);
    }

    public void computeScrollDelta() {
        if(this.f == 0L) {
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }
        long v = AnimationUtils.currentAnimationTimeMillis();
        float f = this.a(v);
        long v1 = v - this.f;
        this.f = v;
        float f1 = ((float)v1) * (f * 4.0f + -4.0f * f * f);
        this.g = (int)(this.c * f1);
        this.h = (int)(f1 * this.d);
    }

    public int getDeltaX() {
        return this.g;
    }

    public int getDeltaY() {
        return this.h;
    }

    public int getHorizontalDirection() {
        return (int)(this.c / Math.abs(this.c));
    }

    public int getVerticalDirection() {
        return (int)(this.d / Math.abs(this.d));
    }

    public boolean isFinished() {
        return this.i > 0L && AnimationUtils.currentAnimationTimeMillis() > this.i + ((long)this.k);
    }

    public void requestStop() {
        long v = AnimationUtils.currentAnimationTimeMillis();
        int v1 = (int)(v - this.e);
        int v2 = this.b;
        if(v1 > v2) {
            v1 = v2;
        }
        else if(v1 < 0) {
            v1 = 0;
        }
        this.k = v1;
        this.j = this.a(v);
        this.i = v;
    }

    public void setRampDownDuration(int v) {
        this.b = v;
    }

    public void setRampUpDuration(int v) {
        this.a = v;
    }

    public void setTargetVelocity(float f, float f1) {
        this.c = f;
        this.d = f1;
    }

    public void start() {
        long v = AnimationUtils.currentAnimationTimeMillis();
        this.e = v;
        this.i = -1L;
        this.f = v;
        this.j = 0.5f;
        this.g = 0;
        this.h = 0;
    }
}

