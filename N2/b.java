package n2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.i;
import o2.j;
import o2.x;
import q2.e;
import r2.d;
import t2.c;

public abstract class b implements f, l, a {
    public final PathMeasure a;
    public final Path b;
    public final Path c;
    public final RectF d;
    public final C e;
    public final c f;
    public final ArrayList g;
    public final float[] h;
    public final m2.a i;
    public final j j;
    public final o2.f k;
    public final ArrayList l;
    public final j m;
    public x n;
    public o2.f o;
    public float p;
    public final i q;

    public b(C c0, c c1, Paint.Cap paint$Cap0, Paint.Join paint$Join0, float f, d d0, r2.b b0, List list0, r2.b b1) {
        super();
        this.a = new PathMeasure();
        this.b = new Path();
        this.c = new Path();
        this.d = new RectF();
        this.g = new ArrayList();
        m2.a a0 = new m2.a(1);
        this.i = a0;
        this.p = 0.0f;
        this.e = c0;
        this.f = c1;
        a0.setStyle(Paint.Style.STROKE);
        a0.setStrokeCap(paint$Cap0);
        a0.setStrokeJoin(paint$Join0);
        a0.setStrokeMiter(f);
        this.k = d0.createAnimation();
        this.j = b0.createAnimation();
        this.m = b1 == null ? null : b1.createAnimation();
        this.l = new ArrayList(list0.size());
        this.h = new float[list0.size()];
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            j j0 = ((r2.b)list0.get(v1)).createAnimation();
            this.l.add(j0);
        }
        c1.addAnimation(this.k);
        c1.addAnimation(this.j);
        for(int v2 = 0; v2 < this.l.size(); ++v2) {
            c1.addAnimation(((o2.f)this.l.get(v2)));
        }
        j j1 = this.m;
        if(j1 != null) {
            c1.addAnimation(j1);
        }
        this.k.addUpdateListener(this);
        this.j.addUpdateListener(this);
        for(int v = 0; v < list0.size(); ++v) {
            ((o2.f)this.l.get(v)).addUpdateListener(this);
        }
        j j2 = this.m;
        if(j2 != null) {
            j2.addUpdateListener(this);
        }
        if(c1.getBlurEffect() != null) {
            j j3 = c1.getBlurEffect().getBlurriness().createAnimation();
            this.o = j3;
            j3.addUpdateListener(this);
            c1.addAnimation(this.o);
        }
        if(c1.getDropShadowEffect() != null) {
            this.q = new i(this, c1, c1.getDropShadowEffect());
        }
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.OPACITY) {
            this.k.setValueCallback(c0);
            return;
        }
        if(object0 == I.STROKE_WIDTH) {
            this.j.setValueCallback(c0);
            return;
        }
        c c1 = this.f;
        if(object0 == I.COLOR_FILTER) {
            x x0 = this.n;
            if(x0 != null) {
                c1.removeAnimation(x0);
            }
            if(c0 == null) {
                this.n = null;
                return;
            }
            x x1 = new x(c0);
            this.n = x1;
            x1.addUpdateListener(this);
            c1.addAnimation(this.n);
            return;
        }
        if(object0 == I.BLUR_RADIUS) {
            o2.f f0 = this.o;
            if(f0 != null) {
                f0.setValueCallback(c0);
                return;
            }
            x x2 = new x(c0);
            this.o = x2;
            x2.addUpdateListener(this);
            c1.addAnimation(this.o);
            return;
        }
        i i0 = this.q;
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

    @Override  // n2.f
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        float f15;
        float[] arr_f;
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("StrokeContent#draw");
        }
        if(w2.j.hasZeroScaleAxis(matrix0)) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("StrokeContent#draw");
            }
            return;
        }
        int v1 = (int)(((float)v) / 255.0f * ((float)((o2.l)this.k).getIntValue()) / 100.0f * 255.0f);
        m2.a a0 = this.i;
        a0.setAlpha(w2.i.clamp(v1, 0, 0xFF));
        float f = this.j.getFloatValue();
        a0.setStrokeWidth(w2.j.getScale(matrix0) * f);
        if(a0.getStrokeWidth() <= 0.0f) {
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("StrokeContent#draw");
            }
            return;
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("StrokeContent#applyDashPattern");
        }
        ArrayList arrayList0 = this.l;
        if(!arrayList0.isEmpty()) {
            float f1 = w2.j.getScale(matrix0);
            for(int v2 = 0; true; ++v2) {
                arr_f = this.h;
                if(v2 >= arrayList0.size()) {
                    break;
                }
                float f2 = (float)(((Float)((o2.f)arrayList0.get(v2)).getValue()));
                arr_f[v2] = f2;
                if(v2 % 2 != 0) {
                    if(f2 < 0.1f) {
                        arr_f[v2] = 0.1f;
                    }
                }
                else if(f2 < 1.0f) {
                    arr_f[v2] = 1.0f;
                }
                arr_f[v2] *= f1;
            }
            a0.setPathEffect(new DashPathEffect(arr_f, (this.m == null ? 0.0f : ((float)(((Float)this.m.getValue()))) * f1)));
            if(com.airbnb.lottie.c.isTraceEnabled()) {
                com.airbnb.lottie.c.endSection("StrokeContent#applyDashPattern");
            }
        }
        else if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("StrokeContent#applyDashPattern");
        }
        x x0 = this.n;
        if(x0 != null) {
            a0.setColorFilter(((ColorFilter)x0.getValue()));
        }
        o2.f f3 = this.o;
        if(f3 != null) {
            float f4 = (float)(((Float)f3.getValue()));
            if(f4 == 0.0f) {
                a0.setMaskFilter(null);
            }
            else if(f4 != this.p) {
                a0.setMaskFilter(this.f.getBlurMaskFilter(f4));
            }
            this.p = f4;
        }
        i i0 = this.q;
        if(i0 != null) {
            i0.applyTo(a0, matrix0, w2.j.mixOpacities(v, v1));
        }
        for(int v3 = 0; true; ++v3) {
            ArrayList arrayList1 = this.g;
            if(v3 >= arrayList1.size()) {
                break;
            }
            n2.a a1 = (n2.a)arrayList1.get(v3);
            Path path0 = this.b;
            ArrayList arrayList2 = a1.a;
            if(a1.b == null) {
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.beginSection("StrokeContent#buildPath");
                }
                path0.reset();
                for(int v6 = arrayList2.size() - 1; v6 >= 0; --v6) {
                    path0.addPath(((o)arrayList2.get(v6)).getPath(), matrix0);
                }
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.endSection("StrokeContent#buildPath");
                    com.airbnb.lottie.c.beginSection("StrokeContent#drawPath");
                }
                canvas0.drawPath(path0, a0);
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.endSection("StrokeContent#drawPath");
                }
            }
            else {
                if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.beginSection("StrokeContent#applyTrimPath");
                }
                n2.x x1 = a1.b;
                if(x1 != null) {
                    path0.reset();
                    for(int v4 = arrayList2.size() - 1; v4 >= 0; --v4) {
                        path0.addPath(((o)arrayList2.get(v4)).getPath(), matrix0);
                    }
                    float f5 = ((float)(((Float)x1.getStart().getValue()))) / 100.0f;
                    float f6 = ((float)(((Float)x1.getEnd().getValue()))) / 100.0f;
                    float f7 = ((float)(((Float)x1.getOffset().getValue()))) / 360.0f;
                    if(f5 >= 0.01f || f6 <= 0.99f) {
                        PathMeasure pathMeasure0 = this.a;
                        pathMeasure0.setPath(path0, false);
                        float f8;
                        for(f8 = pathMeasure0.getLength(); pathMeasure0.nextContour(); f8 += pathMeasure0.getLength()) {
                        }
                        float f9 = f7 * f8;
                        float f10 = f5 * f8 + f9;
                        float f11 = Math.min(f6 * f8 + f9, f10 + f8 - 1.0f);
                        int v5 = arrayList2.size() - 1;
                        float f12 = 0.0f;
                        while(v5 >= 0) {
                            Path path1 = this.c;
                            path1.set(((o)arrayList2.get(v5)).getPath());
                            path1.transform(matrix0);
                            pathMeasure0.setPath(path1, false);
                            float f13 = pathMeasure0.getLength();
                            if(f11 > f8) {
                                float f14 = f11 - f8;
                                if(f14 < f12 + f13 && f12 < f14) {
                                    f15 = f8;
                                    w2.j.applyTrimPathIfNeeded(path1, (f10 > f8 ? (f10 - f8) / f13 : 0.0f), Math.min(f14 / f13, 1.0f), 0.0f);
                                    canvas0.drawPath(path1, a0);
                                }
                            }
                            else {
                                f15 = f8;
                                float f16 = f12 + f13;
                                if(f16 >= f10 && f12 <= f11) {
                                    if(f16 > f11 || f10 >= f12) {
                                        w2.j.applyTrimPathIfNeeded(path1, (f10 < f12 ? 0.0f : (f10 - f12) / f13), (f11 > f16 ? 1.0f : (f11 - f12) / f13), 0.0f);
                                    }
                                    canvas0.drawPath(path1, a0);
                                }
                            }
                            f12 += f13;
                            --v5;
                            f8 = f15;
                        }
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.endSection("StrokeContent#applyTrimPath");
                        }
                    }
                    else {
                        canvas0.drawPath(path0, a0);
                        if(com.airbnb.lottie.c.isTraceEnabled()) {
                            com.airbnb.lottie.c.endSection("StrokeContent#applyTrimPath");
                        }
                    }
                }
                else if(com.airbnb.lottie.c.isTraceEnabled()) {
                    com.airbnb.lottie.c.endSection("StrokeContent#applyTrimPath");
                }
            }
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("StrokeContent#draw");
        }
    }

    @Override  // n2.f
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("StrokeContent#getBounds");
        }
        Path path0 = this.b;
        path0.reset();
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.g;
            if(v >= arrayList0.size()) {
                break;
            }
            n2.a a0 = (n2.a)arrayList0.get(v);
            for(int v1 = 0; v1 < a0.a.size(); ++v1) {
                path0.addPath(((o)a0.a.get(v1)).getPath(), matrix0);
            }
        }
        path0.computeBounds(this.d, false);
        float f = this.j.getFloatValue();
        this.d.set(this.d.left - f / 2.0f, this.d.top - f / 2.0f, this.d.right + f / 2.0f, this.d.bottom + f / 2.0f);
        rectF0.set(this.d);
        rectF0.set(rectF0.left - 1.0f, rectF0.top - 1.0f, rectF0.right + 1.0f, rectF0.bottom + 1.0f);
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("StrokeContent#getBounds");
        }
    }

    @Override  // n2.l, n2.f
    public abstract String getName();

    @Override  // o2.a
    public void onValueChanged() {
        this.e.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        w2.i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.l, n2.f
    public void setContents(List list0, List list1) {
        ArrayList arrayList0;
        int v = list0.size() - 1;
        Object object0 = null;
        n2.x x0 = null;
        while(v >= 0) {
            n2.d d0 = (n2.d)list0.get(v);
            if(d0 instanceof n2.x && ((n2.x)d0).d == ShapeTrimPath.Type.INDIVIDUALLY) {
                x0 = (n2.x)d0;
            }
            --v;
        }
        if(x0 != null) {
            x0.a(this);
        }
        for(int v1 = list1.size() - 1; true; --v1) {
            arrayList0 = this.g;
            if(v1 < 0) {
                break;
            }
            n2.d d1 = (n2.d)list1.get(v1);
            if(d1 instanceof n2.x && ((n2.x)d1).d == ShapeTrimPath.Type.INDIVIDUALLY) {
                if(object0 != null) {
                    arrayList0.add(object0);
                }
                n2.a a0 = new n2.a(((n2.x)d1));
                ((n2.x)d1).a(this);
                object0 = a0;
            }
            else if(d1 instanceof o) {
                if(object0 == null) {
                    object0 = new n2.a(x0);
                }
                object0.a.add(((o)d1));
            }
        }
        if(object0 != null) {
            arrayList0.add(object0);
        }
    }
}

