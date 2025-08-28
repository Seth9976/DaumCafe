package n2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.g;
import o2.i;
import o2.j;
import o2.x;
import q2.e;
import s2.o;
import t2.c;

public final class h implements f, l, a {
    public final Path a;
    public final m2.a b;
    public final c c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final o2.f g;
    public final o2.f h;
    public x i;
    public final C j;
    public o2.f k;
    public float l;
    public final i m;

    public h(C c0, c c1, o o0) {
        super();
        Path path0 = new Path();
        this.a = path0;
        this.b = new m2.a(1);
        this.f = new ArrayList();
        this.c = c1;
        this.d = o0.getName();
        this.e = o0.isHidden();
        this.j = c0;
        if(c1.getBlurEffect() != null) {
            j j0 = c1.getBlurEffect().getBlurriness().createAnimation();
            this.k = j0;
            j0.addUpdateListener(this);
            c1.addAnimation(this.k);
        }
        if(c1.getDropShadowEffect() != null) {
            this.m = new i(this, c1, c1.getDropShadowEffect());
        }
        if(o0.getColor() != null && o0.getOpacity() != null) {
            path0.setFillType(o0.getFillType());
            o2.f f0 = o0.getColor().createAnimation();
            this.g = f0;
            f0.addUpdateListener(this);
            c1.addAnimation(f0);
            o2.f f1 = o0.getOpacity().createAnimation();
            this.h = f1;
            f1.addUpdateListener(this);
            c1.addAnimation(f1);
            return;
        }
        this.g = null;
        this.h = null;
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.COLOR) {
            this.g.setValueCallback(c0);
            return;
        }
        if(object0 == I.OPACITY) {
            this.h.setValueCallback(c0);
            return;
        }
        c c1 = this.c;
        if(object0 == I.COLOR_FILTER) {
            x x0 = this.i;
            if(x0 != null) {
                c1.removeAnimation(x0);
            }
            if(c0 == null) {
                this.i = null;
                return;
            }
            x x1 = new x(c0);
            this.i = x1;
            x1.addUpdateListener(this);
            c1.addAnimation(this.i);
            return;
        }
        if(object0 == I.BLUR_RADIUS) {
            o2.f f0 = this.k;
            if(f0 != null) {
                f0.setValueCallback(c0);
                return;
            }
            x x2 = new x(c0);
            this.k = x2;
            x2.addUpdateListener(this);
            c1.addAnimation(this.k);
            return;
        }
        i i0 = this.m;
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
        if(this.e) {
            return;
        }
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.beginSection("FillContent#draw");
        }
        int v1 = ((g)this.g).getIntValue();
        int v2 = (int)(((float)v) / 255.0f * ((float)(((int)(((Integer)this.h.getValue()))))) / 100.0f * 255.0f);
        m2.a a0 = this.b;
        a0.setColor(v1 & 0xFFFFFF | w2.i.clamp(v2, 0, 0xFF) << 24);
        x x0 = this.i;
        if(x0 != null) {
            a0.setColorFilter(((ColorFilter)x0.getValue()));
        }
        o2.f f0 = this.k;
        if(f0 != null) {
            float f1 = (float)(((Float)f0.getValue()));
            if(f1 == 0.0f) {
                a0.setMaskFilter(null);
            }
            else if(f1 != this.l) {
                a0.setMaskFilter(this.c.getBlurMaskFilter(f1));
            }
            this.l = f1;
        }
        i i0 = this.m;
        if(i0 != null) {
            i0.applyTo(a0, matrix0, w2.j.mixOpacities(v, v2));
        }
        Path path0 = this.a;
        path0.reset();
        for(int v3 = 0; true; ++v3) {
            ArrayList arrayList0 = this.f;
            if(v3 >= arrayList0.size()) {
                break;
            }
            path0.addPath(((n2.o)arrayList0.get(v3)).getPath(), matrix0);
        }
        canvas0.drawPath(path0, a0);
        if(com.airbnb.lottie.c.isTraceEnabled()) {
            com.airbnb.lottie.c.endSection("FillContent#draw");
        }
    }

    @Override  // n2.f
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        Path path0 = this.a;
        path0.reset();
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.f;
            if(v >= arrayList0.size()) {
                break;
            }
            path0.addPath(((n2.o)arrayList0.get(v)).getPath(), matrix0);
        }
        path0.computeBounds(rectF0, false);
        rectF0.set(rectF0.left - 1.0f, rectF0.top - 1.0f, rectF0.right + 1.0f, rectF0.bottom + 1.0f);
    }

    @Override  // n2.f, n2.l
    public String getName() {
        return this.d;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.j.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        w2.i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.f, n2.l
    public void setContents(List list0, List list1) {
        for(int v = 0; v < list1.size(); ++v) {
            d d0 = (d)list1.get(v);
            if(d0 instanceof n2.o) {
                this.f.add(((n2.o)d0));
            }
        }
    }
}

