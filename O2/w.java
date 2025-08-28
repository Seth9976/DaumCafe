package o2;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.I;
import java.util.Collections;
import r2.n;
import t2.c;
import x2.d;

public final class w {
    public final Matrix a;
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public f f;
    public f g;
    public f h;
    public f i;
    public f j;
    public j k;
    public j l;
    public f m;
    public f n;
    public final boolean o;

    public w(n n0) {
        super();
        this.a = new Matrix();
        this.f = n0.getAnchorPoint() == null ? null : n0.getAnchorPoint().createAnimation();
        this.g = n0.getPosition() == null ? null : n0.getPosition().createAnimation();
        this.h = n0.getScale() == null ? null : n0.getScale().createAnimation();
        this.i = n0.getRotation() == null ? null : n0.getRotation().createAnimation();
        this.k = n0.getSkew() == null ? null : n0.getSkew().createAnimation();
        this.o = n0.isAutoOrient();
        if(this.k == null) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        else {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        }
        this.l = n0.getSkewAngle() == null ? null : n0.getSkewAngle().createAnimation();
        if(n0.getOpacity() != null) {
            this.j = n0.getOpacity().createAnimation();
        }
        this.m = n0.getStartOpacity() == null ? null : n0.getStartOpacity().createAnimation();
        if(n0.getEndOpacity() != null) {
            this.n = n0.getEndOpacity().createAnimation();
            return;
        }
        this.n = null;
    }

    public final void a() {
        for(int v = 0; v < 9; ++v) {
            this.e[v] = 0.0f;
        }
    }

    public void addAnimationsToLayer(c c0) {
        c0.addAnimation(this.j);
        c0.addAnimation(this.m);
        c0.addAnimation(this.n);
        c0.addAnimation(this.f);
        c0.addAnimation(this.g);
        c0.addAnimation(this.h);
        c0.addAnimation(this.i);
        c0.addAnimation(this.k);
        c0.addAnimation(this.l);
    }

    public void addListener(a a0) {
        f f0 = this.j;
        if(f0 != null) {
            f0.addUpdateListener(a0);
        }
        f f1 = this.m;
        if(f1 != null) {
            f1.addUpdateListener(a0);
        }
        f f2 = this.n;
        if(f2 != null) {
            f2.addUpdateListener(a0);
        }
        f f3 = this.f;
        if(f3 != null) {
            f3.addUpdateListener(a0);
        }
        f f4 = this.g;
        if(f4 != null) {
            f4.addUpdateListener(a0);
        }
        f f5 = this.h;
        if(f5 != null) {
            f5.addUpdateListener(a0);
        }
        f f6 = this.i;
        if(f6 != null) {
            f6.addUpdateListener(a0);
        }
        j j0 = this.k;
        if(j0 != null) {
            j0.addUpdateListener(a0);
        }
        j j1 = this.l;
        if(j1 != null) {
            j1.addUpdateListener(a0);
        }
    }

    public boolean applyValueCallback(Object object0, x2.c c0) {
        if(object0 == I.TRANSFORM_ANCHOR_POINT) {
            f f0 = this.f;
            if(f0 == null) {
                this.f = new x(c0, new PointF());
                return true;
            }
            f0.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_POSITION) {
            f f1 = this.g;
            if(f1 == null) {
                this.g = new x(c0, new PointF());
                return true;
            }
            f1.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_POSITION_X) {
            f f2 = this.g;
            if(f2 instanceof t) {
                ((t)f2).setXValueCallback(c0);
                return true;
            }
        }
        if(object0 == I.TRANSFORM_POSITION_Y) {
            f f3 = this.g;
            if(f3 instanceof t) {
                ((t)f3).setYValueCallback(c0);
                return true;
            }
        }
        if(object0 == I.TRANSFORM_SCALE) {
            f f4 = this.h;
            if(f4 == null) {
                this.h = new x(c0, new d());
                return true;
            }
            f4.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_ROTATION) {
            f f5 = this.i;
            if(f5 == null) {
                this.i = new x(c0, 0.0f);
                return true;
            }
            f5.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_OPACITY) {
            f f6 = this.j;
            if(f6 == null) {
                this.j = new x(c0, 100);
                return true;
            }
            f6.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_START_OPACITY) {
            f f7 = this.m;
            if(f7 == null) {
                this.m = new x(c0, 100.0f);
                return true;
            }
            f7.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_END_OPACITY) {
            f f8 = this.n;
            if(f8 == null) {
                this.n = new x(c0, 100.0f);
                return true;
            }
            f8.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_SKEW) {
            if(this.k == null) {
                this.k = new j(Collections.singletonList(new x2.a(0.0f)));
            }
            this.k.setValueCallback(c0);
            return true;
        }
        if(object0 == I.TRANSFORM_SKEW_ANGLE) {
            if(this.l == null) {
                this.l = new j(Collections.singletonList(new x2.a(0.0f)));
            }
            this.l.setValueCallback(c0);
            return true;
        }
        return false;
    }

    public f getEndOpacity() {
        return this.n;
    }

    public Matrix getMatrix() {
        Matrix matrix0 = this.a;
        matrix0.reset();
        f f0 = this.g;
        if(f0 != null) {
            PointF pointF0 = (PointF)f0.getValue();
            if(pointF0 != null) {
                float f1 = pointF0.x;
                if(f1 != 0.0f || pointF0.y != 0.0f) {
                    matrix0.preTranslate(f1, pointF0.y);
                }
            }
        }
        if(!this.o) {
            f f5 = this.i;
            if(f5 != null) {
                float f6 = f5 instanceof x ? ((float)(((Float)f5.getValue()))) : ((j)f5).getFloatValue();
                if(f6 != 0.0f) {
                    matrix0.preRotate(f6);
                }
            }
        }
        else if(f0 != null) {
            float f2 = f0.getProgress();
            PointF pointF1 = (PointF)f0.getValue();
            float f3 = pointF1.x;
            float f4 = pointF1.y;
            f0.setProgress(f2 + 0.0001f);
            PointF pointF2 = (PointF)f0.getValue();
            f0.setProgress(f2);
            matrix0.preRotate(((float)Math.toDegrees(Math.atan2(pointF2.y - f4, pointF2.x - f3))));
        }
        j j0 = this.k;
        if(j0 != null) {
            float f7 = this.l == null ? 0.0f : ((float)Math.cos(Math.toRadians(90.0f - this.l.getFloatValue())));
            float f8 = this.l == null ? 1.0f : ((float)Math.sin(Math.toRadians(90.0f - this.l.getFloatValue())));
            double f9 = Math.toRadians(j0.getFloatValue());
            this.a();
            this.e[0] = f7;
            this.e[1] = f8;
            this.e[3] = -f8;
            this.e[4] = f7;
            this.e[8] = 1.0f;
            this.b.setValues(this.e);
            this.a();
            this.e[0] = 1.0f;
            this.e[3] = (float)Math.tan(f9);
            this.e[4] = 1.0f;
            this.e[8] = 1.0f;
            this.c.setValues(this.e);
            this.a();
            this.e[0] = f7;
            this.e[1] = -f8;
            this.e[3] = f8;
            this.e[4] = f7;
            this.e[8] = 1.0f;
            this.d.setValues(this.e);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            matrix0.preConcat(this.d);
        }
        f f10 = this.h;
        if(f10 != null) {
            d d0 = (d)f10.getValue();
            if(d0 != null && (d0.getScaleX() != 1.0f || d0.getScaleY() != 1.0f)) {
                matrix0.preScale(d0.getScaleX(), d0.getScaleY());
            }
        }
        f f11 = this.f;
        if(f11 != null) {
            PointF pointF3 = (PointF)f11.getValue();
            if(pointF3 != null) {
                float f12 = pointF3.x;
                if(f12 != 0.0f || pointF3.y != 0.0f) {
                    matrix0.preTranslate(-f12, -pointF3.y);
                }
            }
        }
        return matrix0;
    }

    public Matrix getMatrixForRepeater(float f) {
        PointF pointF0 = null;
        PointF pointF1 = this.g == null ? null : ((PointF)this.g.getValue());
        d d0 = this.h == null ? null : ((d)this.h.getValue());
        Matrix matrix0 = this.a;
        matrix0.reset();
        if(pointF1 != null) {
            matrix0.preTranslate(pointF1.x * f, pointF1.y * f);
        }
        if(d0 != null) {
            matrix0.preScale(((float)Math.pow(d0.getScaleX(), f)), ((float)Math.pow(d0.getScaleY(), f)));
        }
        f f1 = this.i;
        if(f1 != null) {
            float f2 = (float)(((Float)f1.getValue()));
            f f3 = this.f;
            if(f3 != null) {
                pointF0 = (PointF)f3.getValue();
            }
            float f4 = 0.0f;
            float f5 = pointF0 == null ? 0.0f : pointF0.x;
            if(pointF0 != null) {
                f4 = pointF0.y;
            }
            matrix0.preRotate(f2 * f, f5, f4);
        }
        return matrix0;
    }

    public f getOpacity() {
        return this.j;
    }

    public f getStartOpacity() {
        return this.m;
    }

    public void setProgress(float f) {
        f f1 = this.j;
        if(f1 != null) {
            f1.setProgress(f);
        }
        f f2 = this.m;
        if(f2 != null) {
            f2.setProgress(f);
        }
        f f3 = this.n;
        if(f3 != null) {
            f3.setProgress(f);
        }
        f f4 = this.f;
        if(f4 != null) {
            f4.setProgress(f);
        }
        f f5 = this.g;
        if(f5 != null) {
            f5.setProgress(f);
        }
        f f6 = this.h;
        if(f6 != null) {
            f6.setProgress(f);
        }
        f f7 = this.i;
        if(f7 != null) {
            f7.setProgress(f);
        }
        j j0 = this.k;
        if(j0 != null) {
            j0.setProgress(f);
        }
        j j1 = this.l;
        if(j1 != null) {
            j1.setProgress(f);
        }
    }
}

