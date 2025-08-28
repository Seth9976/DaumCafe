package n2;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.util.List;
import o2.a;
import o2.f;
import q2.e;
import s2.b;
import w2.i;

public final class g implements l, o, a {
    public final Path a;
    public final String b;
    public final C c;
    public final f d;
    public final f e;
    public final b f;
    public final c g;
    public boolean h;

    public g(C c0, t2.c c1, b b0) {
        super();
        this.a = new Path();
        this.g = new c();
        this.b = b0.getName();
        this.c = c0;
        f f0 = b0.getSize().createAnimation();
        this.d = f0;
        f f1 = b0.getPosition().createAnimation();
        this.e = f1;
        this.f = b0;
        c1.addAnimation(f0);
        c1.addAnimation(f1);
        f0.addUpdateListener(this);
        f1.addUpdateListener(this);
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.ELLIPSE_SIZE) {
            this.d.setValueCallback(c0);
            return;
        }
        if(object0 == I.POSITION) {
            this.e.setValueCallback(c0);
        }
    }

    @Override  // n2.o, n2.l
    public String getName() {
        return this.b;
    }

    @Override  // n2.o
    public Path getPath() {
        Path path0 = this.a;
        if(this.h) {
            return path0;
        }
        path0.reset();
        b b0 = this.f;
        if(b0.isHidden()) {
            this.h = true;
            return path0;
        }
        PointF pointF0 = (PointF)this.d.getValue();
        float f = pointF0.x / 2.0f;
        float f1 = pointF0.y / 2.0f;
        path0.reset();
        if(b0.isReversed()) {
            path0.moveTo(0.0f, -f1);
            float f2 = 0.0f - f * 0.55228f;
            float f3 = 0.0f - f1 * 0.55228f;
            path0.cubicTo(f2, -f1, -f, f3, -f, 0.0f);
            float f4 = f1 * 0.55228f + 0.0f;
            path0.cubicTo(-f, f4, f2, f1, 0.0f, f1);
            float f5 = f * 0.55228f + 0.0f;
            path0.cubicTo(f5, f1, f, f4, f, 0.0f);
            path0.cubicTo(f, f3, f5, -f1, 0.0f, -f1);
        }
        else {
            path0.moveTo(0.0f, -f1);
            float f6 = f * 0.55228f + 0.0f;
            float f7 = 0.0f - f1 * 0.55228f;
            path0.cubicTo(f6, -f1, f, f7, f, 0.0f);
            float f8 = f1 * 0.55228f + 0.0f;
            path0.cubicTo(f, f8, f6, f1, 0.0f, f1);
            float f9 = 0.0f - f * 0.55228f;
            path0.cubicTo(f9, f1, -f, f8, -f, 0.0f);
            path0.cubicTo(-f, f7, f9, -f1, 0.0f, -f1);
        }
        PointF pointF1 = (PointF)this.e.getValue();
        path0.offset(pointF1.x, pointF1.y);
        path0.close();
        this.g.apply(path0);
        this.h = true;
        return path0;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.o, n2.l
    public void setContents(List list0, List list1) {
        for(int v = 0; v < list0.size(); ++v) {
            d d0 = (d)list0.get(v);
            if(d0 instanceof x && ((x)d0).d == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                this.g.a.add(((x)d0));
                ((x)d0).a(this);
            }
        }
    }
}

