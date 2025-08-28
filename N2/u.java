package n2;

import android.graphics.Path.FillType;
import android.graphics.Path;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.s;
import q2.e;
import s2.q;
import w2.i;

public final class u implements l, o, a {
    public final Path a;
    public final String b;
    public final boolean c;
    public final C d;
    public final s e;
    public boolean f;
    public final c g;

    public u(C c0, t2.c c1, q q0) {
        super();
        this.a = new Path();
        this.g = new c();
        this.b = q0.getName();
        this.c = q0.isHidden();
        this.d = c0;
        s s0 = q0.getShapePath().createAnimation();
        this.e = s0;
        c1.addAnimation(s0);
        s0.addUpdateListener(this);
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(object0 == I.PATH) {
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
        s s0 = this.e;
        if(this.f && !s0.hasValueCallback()) {
            return path0;
        }
        path0.reset();
        if(this.c) {
            this.f = true;
            return path0;
        }
        Path path1 = (Path)s0.getValue();
        if(path1 == null) {
            return path0;
        }
        path0.set(path1);
        path0.setFillType(Path.FillType.EVEN_ODD);
        this.g.apply(path0);
        this.f = true;
        return path0;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(e e0, int v, List list0, e e1) {
        i.resolveKeyPath(e0, v, list0, e1, this);
    }

    @Override  // n2.o, n2.l
    public void setContents(List list0, List list1) {
        List list2 = null;
        for(int v = 0; v < list0.size(); ++v) {
            d d0 = (d)list0.get(v);
            if(d0 instanceof x && ((x)d0).d == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                this.g.a.add(((x)d0));
                ((x)d0).a(this);
            }
            else if(d0 instanceof v) {
                if(list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(((v)d0));
            }
        }
        this.e.setShapeModifiers(list2);
    }
}

