package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

public final class s1 {
    public static final int UNDEFINED_DURATION = 0x80000000;
    public int a;
    public int b;
    public int c;
    public int d;
    public Interpolator e;
    public boolean f;
    public int g;

    public s1(int v, int v1) {
        this(v, v1, 0x80000000, null);
    }

    public s1(int v, int v1, int v2) {
        this(v, v1, v2, null);
    }

    public s1(int v, int v1, int v2, Interpolator interpolator0) {
        super();
        this.d = -1;
        this.f = false;
        this.g = 0;
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.e = interpolator0;
    }

    public final void a(RecyclerView recyclerView0) {
        int v = this.d;
        if(v >= 0) {
            this.d = -1;
            recyclerView0.jumpToPositionForSmoothScroller(v);
            this.f = false;
            return;
        }
        if(this.f) {
            Interpolator interpolator0 = this.e;
            if(interpolator0 != null && this.c < 1) {
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }
            int v1 = this.c;
            if(v1 < 1) {
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            recyclerView0.mViewFlinger.smoothScrollBy(this.a, this.b, v1, interpolator0);
            int v2 = this.g + 1;
            this.g = v2;
            if(v2 > 10) {
                Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
            }
            this.f = false;
            return;
        }
        this.g = 0;
    }

    public int getDuration() {
        return this.c;
    }

    public int getDx() {
        return this.a;
    }

    public int getDy() {
        return this.b;
    }

    public Interpolator getInterpolator() {
        return this.e;
    }

    public void jumpTo(int v) {
        this.d = v;
    }

    public void setDuration(int v) {
        this.f = true;
        this.c = v;
    }

    public void setDx(int v) {
        this.f = true;
        this.a = v;
    }

    public void setDy(int v) {
        this.f = true;
        this.b = v;
    }

    public void setInterpolator(Interpolator interpolator0) {
        this.f = true;
        this.e = interpolator0;
    }

    public void update(int v, int v1, int v2, Interpolator interpolator0) {
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.e = interpolator0;
        this.f = true;
    }
}

