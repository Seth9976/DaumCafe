package n2;

import android.graphics.BlurMaskFilter.Blur;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import androidx.collection.G;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.x;
import s2.d;
import s2.e;
import t2.c;

public final class i implements f, l, a {
    public final String a;
    public final boolean b;
    public final c c;
    public final G d;
    public final G e;
    public final Path f;
    public final m2.a g;
    public final RectF h;
    public final ArrayList i;
    public final GradientType j;
    public final o2.f k;
    public final o2.f l;
    public final o2.f m;
    public final o2.f n;
    public x o;
    public x p;
    public final C q;
    public final int r;
    public o2.f s;
    public float t;
    public final o2.i u;

    public i(C c0, j j0, c c1, e e0) {
        super();
        this.d = new G();
        this.e = new G();
        Path path0 = new Path();
        this.f = path0;
        this.g = new m2.a(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = c1;
        this.a = e0.getName();
        this.b = e0.isHidden();
        this.q = c0;
        this.j = e0.getGradientType();
        path0.setFillType(e0.getFillType());
        this.r = (int)(j0.getDuration() / 32.0f);
        o2.f f0 = e0.getGradientColor().createAnimation();
        this.k = f0;
        f0.addUpdateListener(this);
        c1.addAnimation(f0);
        o2.f f1 = e0.getOpacity().createAnimation();
        this.l = f1;
        f1.addUpdateListener(this);
        c1.addAnimation(f1);
        o2.f f2 = e0.getStartPoint().createAnimation();
        this.m = f2;
        f2.addUpdateListener(this);
        c1.addAnimation(f2);
        o2.f f3 = e0.getEndPoint().createAnimation();
        this.n = f3;
        f3.addUpdateListener(this);
        c1.addAnimation(f3);
        if(c1.getBlurEffect() != null) {
            o2.j j1 = c1.getBlurEffect().getBlurriness().createAnimation();
            this.s = j1;
            j1.addUpdateListener(this);
            c1.addAnimation(this.s);
        }
        if(c1.getDropShadowEffect() != null) {
            this.u = new o2.i(this, c1, c1.getDropShadowEffect());
        }
    }

    public final int[] a(int[] arr_v) {
        x x0 = this.p;
        if(x0 != null) {
            Integer[] arr_integer = (Integer[])x0.getValue();
            int v = 0;
            if(arr_v.length == arr_integer.length) {
                while(v < arr_v.length) {
                    arr_v[v] = (int)arr_integer[v];
                    ++v;
                }
                return arr_v;
            }
            arr_v = new int[arr_integer.length];
            while(v < arr_integer.length) {
                arr_v[v] = (int)arr_integer[v];
                ++v;
            }
        }
        return arr_v;
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.OPACITY) {
            this.l.setValueCallback(c0);
            return;
        }
        c c1 = this.c;
        if(object0 == I.COLOR_FILTER) {
            x x0 = this.o;
            if(x0 != null) {
                c1.removeAnimation(x0);
            }
            if(c0 == null) {
                this.o = null;
                return;
            }
            x x1 = new x(c0);
            this.o = x1;
            x1.addUpdateListener(this);
            c1.addAnimation(this.o);
            return;
        }
        if(object0 == I.GRADIENT_COLOR) {
            x x2 = this.p;
            if(x2 != null) {
                c1.removeAnimation(x2);
            }
            if(c0 == null) {
                this.p = null;
                return;
            }
            this.d.clear();
            this.e.clear();
            x x3 = new x(c0);
            this.p = x3;
            x3.addUpdateListener(this);
            c1.addAnimation(this.p);
            return;
        }
        if(object0 == I.BLUR_RADIUS) {
            o2.f f0 = this.s;
            if(f0 != null) {
                f0.setValueCallback(c0);
                return;
            }
            x x4 = new x(c0);
            this.s = x4;
            x4.addUpdateListener(this);
            c1.addAnimation(this.s);
            return;
        }
        o2.i i0 = this.u;
        if(object0 == I.DROP_SHADOW_COLOR && i0 != null) {
            i0.setColorCallback(c0);
            return;
        }
        if(object0 == I.DROP_SHADOW_OPACITY && i0 != null) {
            i0.setOpacityCallback(c0);
            return;
        }
        if(object0 == I.DROP_SHADOW_DIRECTION && i0 != null) {
            i0.setDirectionCallback(c0);
            return;
        }
        if(object0 == I.DROP_SHADOW_DISTANCE && i0 != null) {
            i0.setDistanceCallback(c0);
            return;
        }
        if(object0 == I.DROP_SHADOW_RADIUS && i0 != null) {
            i0.setRadiusCallback(c0);
        }
    }

    public final int b() {
        int v = Math.round(this.m.getProgress() * ((float)this.r));
        int v1 = Math.round(this.n.getProgress() * ((float)this.r));
        int v2 = Math.round(this.k.getProgress() * ((float)this.r));
        int v3 = v == 0 ? 17 : 0x20F * v;
        if(v1 != 0) {
            v3 = v3 * 0x1F * v1;
        }
        return v2 == 0 ? v3 : v3 * 0x1F * v2;
    }

    @Override  // n2.f
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        LinearGradient linearGradient0;
        if(this.b) {
            return;
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("GradientFillContent#draw");
        }
        Path path0 = this.f;
        path0.reset();
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.i;
            if(v1 >= arrayList0.size()) {
                break;
            }
            path0.addPath(((o)arrayList0.get(v1)).getPath(), matrix0);
        }
        path0.computeBounds(this.h, false);
        o2.f f0 = this.k;
        o2.f f1 = this.n;
        o2.f f2 = this.m;
        if(this.j == GradientType.LINEAR) {
            long v2 = (long)this.b();
            G g0 = this.d;
            linearGradient0 = (LinearGradient)g0.get(v2);
            if(linearGradient0 == null) {
                PointF pointF0 = (PointF)f2.getValue();
                PointF pointF1 = (PointF)f1.getValue();
                d d0 = (d)f0.getValue();
                int[] arr_v = this.a(d0.getColors());
                linearGradient0 = new LinearGradient(pointF0.x, pointF0.y, pointF1.x, pointF1.y, arr_v, d0.getPositions(), Shader.TileMode.CLAMP);
                g0.put(v2, linearGradient0);
            }
        }
        else {
            long v3 = (long)this.b();
            G g1 = this.e;
            linearGradient0 = (RadialGradient)g1.get(v3);
            if(linearGradient0 == null) {
                PointF pointF2 = (PointF)f2.getValue();
                PointF pointF3 = (PointF)f1.getValue();
                d d1 = (d)f0.getValue();
                int[] arr_v1 = this.a(d1.getColors());
                RadialGradient radialGradient0 = new RadialGradient(pointF2.x, pointF2.y, (((float)Math.hypot(pointF3.x - pointF2.x, pointF3.y - pointF2.y)) <= 0.0f ? 0.001f : ((float)Math.hypot(pointF3.x - pointF2.x, pointF3.y - pointF2.y))), arr_v1, d1.getPositions(), Shader.TileMode.CLAMP);
                g1.put(v3, radialGradient0);
                linearGradient0 = radialGradient0;
            }
        }
        linearGradient0.setLocalMatrix(matrix0);
        m2.a a0 = this.g;
        a0.setShader(linearGradient0);
        x x0 = this.o;
        if(x0 != null) {
            a0.setColorFilter(((ColorFilter)x0.getValue()));
        }
        o2.f f3 = this.s;
        if(f3 != null) {
            float f4 = (float)(((Float)f3.getValue()));
            if(f4 == 0.0f) {
                a0.setMaskFilter(null);
            }
            else if(f4 != this.t) {
                a0.setMaskFilter(new BlurMaskFilter(f4, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = f4;
        }
        int v4 = (int)(((float)v) / 255.0f * ((float)(((int)(((Integer)this.l.getValue()))))) / 100.0f * 255.0f);
        a0.setAlpha(w2.i.clamp(v4, 0, 0xFF));
        o2.i i0 = this.u;
        if(i0 != null) {
            i0.applyTo(a0, matrix0, w2.j.mixOpacities(v, v4));
        }
        canvas0.drawPath(path0, a0);
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("GradientFillContent#draw");
        }
    }

    @Override  // n2.f
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        Path path0 = this.f;
        path0.reset();
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.i;
            if(v >= arrayList0.size()) {
                break;
            }
            path0.addPath(((o)arrayList0.get(v)).getPath(), matrix0);
        }
        path0.computeBounds(rectF0, false);
        rectF0.set(rectF0.left - 1.0f, rectF0.top - 1.0f, rectF0.right + 1.0f, rectF0.bottom + 1.0f);
    }

    @Override  // n2.f, n2.l
    public String getName() {
        return this.a;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.q.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(q2.e e0, int v, List list0, q2.e e1) {
        w2.i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.f, n2.l
    public void setContents(List list0, List list1) {
        for(int v = 0; v < list1.size(); ++v) {
            n2.d d0 = (n2.d)list1.get(v);
            if(d0 instanceof o) {
                this.i.add(((o)d0));
            }
        }
    }
}

