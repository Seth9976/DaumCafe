package n2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import o2.a;
import o2.j;
import o2.w;
import t2.c;
import w2.i;

public final class s implements f, k, l, o, a {
    public final Matrix a;
    public final Path b;
    public final C c;
    public final c d;
    public final String e;
    public final boolean f;
    public final j g;
    public final j h;
    public final w i;
    public e j;

    public s(C c0, c c1, s2.l l0) {
        super();
        this.a = new Matrix();
        this.b = new Path();
        this.c = c0;
        this.d = c1;
        this.e = l0.getName();
        this.f = l0.isHidden();
        j j0 = l0.getCopies().createAnimation();
        this.g = j0;
        c1.addAnimation(j0);
        j0.addUpdateListener(this);
        j j1 = l0.getOffset().createAnimation();
        this.h = j1;
        c1.addAnimation(j1);
        j1.addUpdateListener(this);
        w w0 = l0.getTransform().createAnimation();
        this.i = w0;
        w0.addAnimationsToLayer(c1);
        w0.addListener(this);
    }

    @Override  // n2.k
    public void absorbContent(ListIterator listIterator0) {
        if(this.j != null) {
            return;
        }
        while(listIterator0.hasPrevious() && listIterator0.previous() != this) {
        }
        ArrayList arrayList0 = new ArrayList();
        while(listIterator0.hasPrevious()) {
            arrayList0.add(((d)listIterator0.previous()));
            listIterator0.remove();
        }
        Collections.reverse(arrayList0);
        this.j = new e(this.c, this.d, "Repeater", this.f, arrayList0, null);
    }

    @Override  // n2.l
    public void addValueCallback(Object object0, x2.c c0) {
        if(this.i.applyValueCallback(object0, c0)) {
            return;
        }
        if(object0 == I.REPEATER_COPIES) {
            this.g.setValueCallback(c0);
            return;
        }
        if(object0 == I.REPEATER_OFFSET) {
            this.h.setValueCallback(c0);
        }
    }

    @Override  // n2.f
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        float f = (float)(((Float)this.g.getValue()));
        float f1 = (float)(((Float)this.h.getValue()));
        w w0 = this.i;
        float f2 = (float)(((Float)w0.getStartOpacity().getValue()));
        float f3 = (float)(((Float)w0.getEndOpacity().getValue()));
        for(int v1 = ((int)f) - 1; v1 >= 0; --v1) {
            this.a.set(matrix0);
            Matrix matrix1 = w0.getMatrixForRepeater(((float)v1) + f1);
            this.a.preConcat(matrix1);
            this.j.draw(canvas0, this.a, ((int)(i.lerp(f2 / 100.0f, f3 / 100.0f, ((float)v1) / f) * ((float)v))));
        }
    }

    @Override  // n2.f
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        this.j.getBounds(rectF0, matrix0, z);
    }

    @Override  // n2.f, n2.o, n2.l
    public String getName() {
        return this.e;
    }

    @Override  // n2.o
    public Path getPath() {
        Path path0 = this.j.getPath();
        Path path1 = this.b;
        path1.reset();
        float f = (float)(((Float)this.g.getValue()));
        float f1 = (float)(((Float)this.h.getValue()));
        for(int v = ((int)f) - 1; v >= 0; --v) {
            Matrix matrix0 = this.i.getMatrixForRepeater(((float)v) + f1);
            this.a.set(matrix0);
            path1.addPath(path0, this.a);
        }
        return path1;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.c.invalidateSelf();
    }

    @Override  // n2.l
    public void resolveKeyPath(q2.e e0, int v, List list0, q2.e e1) {
        i.resolveKeyPath(e0, v, list0, e1, this);
        for(int v1 = 0; v1 < this.j.getContents().size(); ++v1) {
            d d0 = (d)this.j.getContents().get(v1);
            if(d0 instanceof l) {
                i.resolveKeyPath(e0, v, list0, e1, ((l)d0));
            }
        }
    }

    @Override  // n2.f, n2.o, n2.l
    public void setContents(List list0, List list1) {
        this.j.setContents(list0, list1);
    }
}

