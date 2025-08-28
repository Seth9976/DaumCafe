package androidx.core.widget;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.core.view.G0;

public abstract class c implements View.OnTouchListener {
    public static final int EDGE_TYPE_INSIDE = 0;
    public static final int EDGE_TYPE_INSIDE_EXTEND = 1;
    public static final int EDGE_TYPE_OUTSIDE = 2;
    public static final float NO_MAX = 3.402823E+38f;
    public static final float NO_MIN;
    public static final float RELATIVE_UNSPECIFIED;
    public final a b;
    public final AccelerateInterpolator c;
    public final View d;
    public b e;
    public final float[] f;
    public final float[] g;
    public int h;
    public int i;
    public final float[] j;
    public final float[] k;
    public final float[] l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public static final int s;

    static {
        c.s = 100;
    }

    public c(View view0) {
        super();
        a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a0.e = 0x8000000000000000L;
        a0.i = -1L;
        a0.f = 0L;
        a0.g = 0;
        a0.h = 0;
        this.b = a0;
        this.c = new AccelerateInterpolator();
        this.f = new float[]{0.0f, 0.0f};
        this.g = new float[]{3.402823E+38f, 3.402823E+38f};
        this.j = new float[]{0.0f, 0.0f};
        this.k = new float[]{0.0f, 0.0f};
        this.l = new float[]{3.402823E+38f, 3.402823E+38f};
        this.d = view0;
        DisplayMetrics displayMetrics0 = Resources.getSystem().getDisplayMetrics();
        int v = (int)(displayMetrics0.density * 315.0f + 0.5f);
        float f = (float)(((int)(1575.0f * displayMetrics0.density + 0.5f)));
        this.setMaximumVelocity(f, f);
        this.setMinimumVelocity(((float)v), ((float)v));
        this.setEdgeType(1);
        this.setMaximumEdges(3.402823E+38f, 3.402823E+38f);
        this.setRelativeEdges(0.2f, 0.2f);
        this.setRelativeVelocity(1.0f, 1.0f);
        this.setActivationDelay(c.s);
        this.setRampUpDuration(500);
        this.setRampDownDuration(500);
    }

    public final float a(float f, float f1, float f2, int v) {
        float f5;
        float f3 = c.b(this.f[v] * f1, 0.0f, this.g[v]);
        float f4 = this.c(f1 - f, f3) - this.c(f, f3);
        AccelerateInterpolator accelerateInterpolator0 = this.c;
        if(Float.compare(f4, 0.0f) < 0) {
            f5 = c.b(-accelerateInterpolator0.getInterpolation(-f4), -1.0f, 1.0f);
        }
        else {
            f5 = f4 > 0.0f ? c.b(accelerateInterpolator0.getInterpolation(f4), -1.0f, 1.0f) : 0.0f;
        }
        int v1 = Float.compare(f5, 0.0f);
        if(v1 == 0) {
            return 0.0f;
        }
        float f6 = this.j[v];
        float f7 = this.k[v];
        float f8 = this.l[v];
        float f9 = f6 * f2;
        return v1 <= 0 ? -c.b(-f5 * f9, f7, f8) : c.b(f5 * f9, f7, f8);
    }

    public static float b(float f, float f1, float f2) {
        if(f > f2) {
            return f2;
        }
        return f < f1 ? f1 : f;
    }

    public final float c(float f, float f1) {
        if(f1 == 0.0f) {
            return 0.0f;
        }
        int v = this.h;
        if(v != 0 && v != 1) {
            return v != 2 || f >= 0.0f ? 0.0f : f / -f1;
        }
        if(f < f1) {
            if(Float.compare(f, 0.0f) >= 0) {
                return 1.0f - f / f1;
            }
            return !this.p || v != 1 ? 0.0f : 1.0f;
        }
        return 0.0f;
    }

    public abstract boolean canTargetScrollHorizontally(int arg1);

    public abstract boolean canTargetScrollVertically(int arg1);

    public final boolean d() {
        int v = this.b.getVerticalDirection();
        int v1 = this.b.getHorizontalDirection();
        return v != 0 && this.canTargetScrollVertically(v) || v1 != 0 && this.canTargetScrollHorizontally(v1);
    }

    public boolean isEnabled() {
        return this.q;
    }

    public boolean isExclusive() {
        return this.r;
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        if(!this.q) {
            return false;
        }
        int v = motionEvent0.getActionMasked();
        a a0 = this.b;
        switch(v) {
            case 0: {
                this.o = true;
                this.m = false;
                break;
            }
            case 2: {
                break;
            }
            case 1: 
            case 3: {
                if(this.n) {
                    this.p = false;
                    return this.r && this.p;
                }
                a0.requestStop();
                return this.r && this.p;
            }
            default: {
                return this.r && this.p;
            }
        }
        float f = motionEvent0.getX();
        float f1 = (float)view0.getWidth();
        View view1 = this.d;
        a0.setTargetVelocity(this.a(f, f1, ((float)view1.getWidth()), 0), this.a(motionEvent0.getY(), ((float)view0.getHeight()), ((float)view1.getHeight()), 1));
        if(!this.p && this.d()) {
            if(this.e == null) {
                this.e = new b(this);
            }
            this.p = true;
            this.n = true;
            if(this.m) {
                this.e.run();
            }
            else {
                int v1 = this.i;
                if(v1 > 0) {
                    G0.postOnAnimationDelayed(view1, this.e, ((long)v1));
                }
                else {
                    this.e.run();
                }
            }
            this.m = true;
        }
        return this.r && this.p;
    }

    public abstract void scrollTargetBy(int arg1, int arg2);

    public c setActivationDelay(int v) {
        this.i = v;
        return this;
    }

    public c setEdgeType(int v) {
        this.h = v;
        return this;
    }

    public c setEnabled(boolean z) {
        if(this.q && !z) {
            if(this.n) {
                this.p = false;
            }
            else {
                this.b.requestStop();
            }
        }
        this.q = z;
        return this;
    }

    public c setExclusive(boolean z) {
        this.r = z;
        return this;
    }

    public c setMaximumEdges(float f, float f1) {
        this.g[0] = f;
        this.g[1] = f1;
        return this;
    }

    public c setMaximumVelocity(float f, float f1) {
        this.l[0] = f / 1000.0f;
        this.l[1] = f1 / 1000.0f;
        return this;
    }

    public c setMinimumVelocity(float f, float f1) {
        this.k[0] = f / 1000.0f;
        this.k[1] = f1 / 1000.0f;
        return this;
    }

    public c setRampDownDuration(int v) {
        this.b.setRampDownDuration(v);
        return this;
    }

    public c setRampUpDuration(int v) {
        this.b.setRampUpDuration(v);
        return this;
    }

    public c setRelativeEdges(float f, float f1) {
        this.f[0] = f;
        this.f[1] = f1;
        return this;
    }

    public c setRelativeVelocity(float f, float f1) {
        this.j[0] = f / 1000.0f;
        this.j[1] = f1 / 1000.0f;
        return this;
    }
}

