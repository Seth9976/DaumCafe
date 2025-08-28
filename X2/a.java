package x2;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.j;

public class a {
    public final j a;
    public float b;
    public float c;
    public int d;
    public int e;
    public Float endFrame;
    public Object endValue;
    public float f;
    public float g;
    public final Interpolator interpolator;
    public PointF pathCp1;
    public PointF pathCp2;
    public final float startFrame;
    public final Object startValue;
    public final Interpolator xInterpolator;
    public final Interpolator yInterpolator;

    public a(j j0, Object object0, Object object1, Interpolator interpolator0, float f, Float float0) {
        super();
        this.b = -3987645.75f;
        this.c = -3987645.75f;
        this.d = 0x2EC8FB09;
        this.e = 0x2EC8FB09;
        this.f = 1.401298E-45f;
        this.g = 1.401298E-45f;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.a = j0;
        this.startValue = object0;
        this.endValue = object1;
        this.interpolator = interpolator0;
        this.xInterpolator = null;
        this.yInterpolator = null;
        this.startFrame = f;
        this.endFrame = float0;
    }

    public a(j j0, Object object0, Object object1, Interpolator interpolator0, Interpolator interpolator1, float f, Float float0) {
        super();
        this.b = -3987645.75f;
        this.c = -3987645.75f;
        this.d = 0x2EC8FB09;
        this.e = 0x2EC8FB09;
        this.f = 1.401298E-45f;
        this.g = 1.401298E-45f;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.a = j0;
        this.startValue = object0;
        this.endValue = object1;
        this.interpolator = null;
        this.xInterpolator = interpolator0;
        this.yInterpolator = interpolator1;
        this.startFrame = f;
        this.endFrame = float0;
    }

    public a(j j0, Object object0, Object object1, Interpolator interpolator0, Interpolator interpolator1, Interpolator interpolator2, float f, Float float0) {
        super();
        this.b = -3987645.75f;
        this.c = -3987645.75f;
        this.d = 0x2EC8FB09;
        this.e = 0x2EC8FB09;
        this.f = 1.401298E-45f;
        this.g = 1.401298E-45f;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.a = j0;
        this.startValue = object0;
        this.endValue = object1;
        this.interpolator = interpolator0;
        this.xInterpolator = interpolator1;
        this.yInterpolator = interpolator2;
        this.startFrame = f;
        this.endFrame = float0;
    }

    public a(Object object0) {
        super();
        this.b = -3987645.75f;
        this.c = -3987645.75f;
        this.d = 0x2EC8FB09;
        this.e = 0x2EC8FB09;
        this.f = 1.401298E-45f;
        this.g = 1.401298E-45f;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.a = null;
        this.startValue = object0;
        this.endValue = object0;
        this.interpolator = null;
        this.xInterpolator = null;
        this.yInterpolator = null;
        this.startFrame = 1.401298E-45f;
        this.endFrame = 3.402823E+38f;
    }

    public a(Object object0, Object object1) {
        super();
        this.b = -3987645.75f;
        this.c = -3987645.75f;
        this.d = 0x2EC8FB09;
        this.e = 0x2EC8FB09;
        this.f = 1.401298E-45f;
        this.g = 1.401298E-45f;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.a = null;
        this.startValue = object0;
        this.endValue = object1;
        this.interpolator = null;
        this.xInterpolator = null;
        this.yInterpolator = null;
        this.startFrame = 1.401298E-45f;
        this.endFrame = 3.402823E+38f;
    }

    public boolean containsProgress(float f) {
        return f >= this.getStartProgress() && f < this.getEndProgress();
    }

    public a copyWith(Object object0, Object object1) {
        return new a(object0, object1);
    }

    public float getEndProgress() {
        j j0 = this.a;
        if(j0 == null) {
            return 1.0f;
        }
        if(this.g == 1.401298E-45f) {
            if(this.endFrame == null) {
                this.g = 1.0f;
                return this.g;
            }
            float f = this.getStartProgress();
            this.g = (((float)this.endFrame) - this.startFrame) / j0.getDurationFrames() + f;
        }
        return this.g;
    }

    public float getEndValueFloat() {
        if(this.c == -3987645.75f) {
            this.c = (float)(((Float)this.endValue));
        }
        return this.c;
    }

    public int getEndValueInt() {
        if(this.e == 0x2EC8FB09) {
            this.e = (int)(((Integer)this.endValue));
        }
        return this.e;
    }

    public float getStartProgress() {
        j j0 = this.a;
        if(j0 == null) {
            return 0.0f;
        }
        if(this.f == 1.401298E-45f) {
            this.f = (this.startFrame - j0.getStartFrame()) / j0.getDurationFrames();
        }
        return this.f;
    }

    public float getStartValueFloat() {
        if(this.b == -3987645.75f) {
            this.b = (float)(((Float)this.startValue));
        }
        return this.b;
    }

    public int getStartValueInt() {
        if(this.d == 0x2EC8FB09) {
            this.d = (int)(((Integer)this.startValue));
        }
        return this.d;
    }

    public boolean isStatic() {
        return this.interpolator == null && this.xInterpolator == null && this.yInterpolator == null;
    }

    @Override
    public String toString() {
        return "Keyframe{startValue=" + this.startValue + ", endValue=" + this.endValue + ", startFrame=" + this.startFrame + ", endFrame=" + this.endFrame + ", interpolator=" + this.interpolator + '}';
    }
}

