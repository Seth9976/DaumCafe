package n2;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.util.List;
import o2.a;
import o2.f;
import o2.j;
import q2.e;
import s2.k;
import w2.i;

public final class r implements l, o, a {
    public final Path a;
    public final RectF b;
    public final String c;
    public final boolean d;
    public final C e;
    public final f f;
    public final f g;
    public final j h;
    public final c i;
    public f j;
    public boolean k;

    public r(C c0, t2.c c1, k k0) {
        super();
        this.a = new Path();
        this.b = new RectF();
        this.i = new c();
        this.j = null;
        this.c = k0.getName();
        this.d = k0.isHidden();
        this.e = c0;
        f f0 = k0.getPosition().createAnimation();
        this.f = f0;
        f f1 = k0.getSize().createAnimation();
        this.g = f1;
        j j0 = k0.getCornerRadius().createAnimation();
        this.h = j0;
        c1.addAnimation(f0);
        c1.addAnimation(f1);
        c1.addAnimation(j0);
        f0.addUpdateListener(this);
        f1.addUpdateListener(this);
        j0.addUpdateListener(this);
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.RECTANGLE_SIZE) {
            this.g.setValueCallback(c0);
            return;
        }
        if(object0 == I.POSITION) {
            this.f.setValueCallback(c0);
            return;
        }
        if(object0 == I.CORNER_RADIUS) {
            this.h.setValueCallback(c0);
        }
    }

    @Override  // n2.l, n2.o
    public String getName() {
        return this.c;
    }

    @Override  // n2.o
    public Path getPath() {
        Path path0 = this.a;
        if(this.k) {
            return path0;
        }
        path0.reset();
        if(this.d) {
            this.k = true;
            return path0;
        }
        PointF pointF0 = (PointF)this.g.getValue();
        float f = pointF0.x / 2.0f;
        float f1 = pointF0.y / 2.0f;
        float f2 = this.h == null ? 0.0f : this.h.getFloatValue();
        if(f2 == 0.0f) {
            f f3 = this.j;
            if(f3 != null) {
                f2 = Math.min(((float)(((Float)f3.getValue()))), Math.min(f, f1));
            }
        }
        float f4 = Math.min(f, f1);
        if(f2 > f4) {
            f2 = f4;
        }
        PointF pointF1 = (PointF)this.f.getValue();
        path0.moveTo(pointF1.x + f, pointF1.y - f1 + f2);
        path0.lineTo(pointF1.x + f, pointF1.y + f1 - f2);
        int v = Float.compare(f2, 0.0f);
        RectF rectF0 = this.b;
        if(v > 0) {
            float f5 = pointF1.x + f;
            float f6 = pointF1.y + f1;
            rectF0.set(f5 - f2 * 2.0f, f6 - f2 * 2.0f, f5, f6);
            path0.arcTo(rectF0, 0.0f, 90.0f, false);
        }
        path0.lineTo(pointF1.x - f + f2, pointF1.y + f1);
        if(v > 0) {
            float f7 = pointF1.x - f;
            float f8 = pointF1.y + f1;
            rectF0.set(f7, f8 - f2 * 2.0f, f2 * 2.0f + f7, f8);
            path0.arcTo(rectF0, 90.0f, 90.0f, false);
        }
        path0.lineTo(pointF1.x - f, pointF1.y - f1 + f2);
        if(v > 0) {
            float f9 = pointF1.x - f;
            float f10 = pointF1.y - f1;
            rectF0.set(f9, f10, f9 + f2 * 2.0f, f2 * 2.0f + f10);
            path0.arcTo(rectF0, 180.0f, 90.0f, false);
        }
        path0.lineTo(pointF1.x + f - f2, pointF1.y - f1);
        if(v > 0) {
            float f11 = pointF1.x + f;
            float f12 = pointF1.y - f1;
            rectF0.set(f11 - f2 * 2.0f, f12, f11, f2 * 2.0f + f12);
            path0.arcTo(rectF0, 270.0f, 90.0f, false);
        }
        path0.close();
        this.i.apply(path0);
        this.k = true;
        return path0;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.l, n2.o
    public void setContents(List list0, List list1) {
        for(int v = 0; v < list0.size(); ++v) {
            d d0 = (d)list0.get(v);
            if(d0 instanceof x && ((x)d0).d == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                this.i.a.add(((x)d0));
                ((x)d0).a(this);
            }
            else if(d0 instanceof t) {
                this.j = ((t)d0).getRoundedCorners();
            }
        }
    }
}

