package n2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.w;
import r2.n;
import s2.p;
import t2.c;

public final class e implements f, o, a, q2.f {
    public final m2.a a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final ArrayList h;
    public final C i;
    public ArrayList j;
    public final w k;

    public e(C c0, c c1, String s, boolean z, ArrayList arrayList0, n n0) {
        super();
        this.a = new m2.a();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = s;
        this.i = c0;
        this.g = z;
        this.h = arrayList0;
        if(n0 != null) {
            w w0 = n0.createAnimation();
            this.k = w0;
            w0.addAnimationsToLayer(c1);
            w0.addListener(this);
        }
        ArrayList arrayList1 = new ArrayList();
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            d d0 = (d)arrayList0.get(v);
            if(d0 instanceof k) {
                arrayList1.add(((k)d0));
            }
        }
        for(int v1 = arrayList1.size() - 1; v1 >= 0; --v1) {
            ((k)arrayList1.get(v1)).absorbContent(arrayList0.listIterator(arrayList0.size()));
        }
    }

    public e(C c0, c c1, p p0, j j0) {
        n n0;
        String s = p0.getName();
        boolean z = p0.isHidden();
        List list0 = p0.getItems();
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            d d0 = ((s2.c)list0.get(v1)).toContent(c0, j0, c1);
            if(d0 != null) {
                arrayList0.add(d0);
            }
        }
        List list1 = p0.getItems();
        for(int v = 0; true; ++v) {
            n0 = null;
            if(v >= list1.size()) {
                break;
            }
            s2.c c2 = (s2.c)list1.get(v);
            if(c2 instanceof n) {
                n0 = (n)c2;
                break;
            }
        }
        this(c0, c1, s, z, arrayList0, n0);
    }

    public final List a() {
        if(this.j == null) {
            this.j = new ArrayList();
            for(int v = 0; true; ++v) {
                ArrayList arrayList0 = this.h;
                if(v >= arrayList0.size()) {
                    break;
                }
                d d0 = (d)arrayList0.get(v);
                if(d0 instanceof o) {
                    this.j.add(((o)d0));
                }
            }
        }
        return this.j;
    }

    @Override  // q2.f
    public void addValueCallback(Object object0, x2.c c0) {
        w w0 = this.k;
        if(w0 != null) {
            w0.applyValueCallback(object0, c0);
        }
    }

    @Override  // n2.f
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        if(this.g) {
            return;
        }
        Matrix matrix1 = this.c;
        matrix1.set(matrix0);
        w w0 = this.k;
        if(w0 != null) {
            matrix1.preConcat(w0.getMatrix());
            v = (int)(((float)(w0.getOpacity() == null ? 100 : ((int)(((Integer)w0.getOpacity().getValue()))))) / 100.0f * ((float)v) / 255.0f * 255.0f);
        }
        ArrayList arrayList0 = this.h;
        boolean z = false;
        if(this.i.isApplyingOpacityToLayersEnabled()) {
            int v2 = 0;
            for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                if(arrayList0.get(v1) instanceof f) {
                    ++v2;
                    if(v2 >= 2) {
                        if(v == 0xFF) {
                            break;
                        }
                        z = true;
                        break;
                    }
                }
            }
        }
        if(z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.getBounds(this.b, matrix1, true);
            this.a.setAlpha(v);
            w2.j.saveLayerCompat(canvas0, this.b, this.a);
        }
        if(z) {
            v = 0xFF;
        }
        for(int v3 = arrayList0.size() - 1; v3 >= 0; --v3) {
            Object object0 = arrayList0.get(v3);
            if(object0 instanceof f) {
                ((f)object0).draw(canvas0, matrix1, v);
            }
        }
        if(z) {
            canvas0.restore();
        }
    }

    @Override  // n2.f
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        Matrix matrix1 = this.c;
        matrix1.set(matrix0);
        w w0 = this.k;
        if(w0 != null) {
            matrix1.preConcat(w0.getMatrix());
        }
        RectF rectF1 = this.e;
        rectF1.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList0 = this.h;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            d d0 = (d)arrayList0.get(v);
            if(d0 instanceof f) {
                ((f)d0).getBounds(rectF1, matrix1, z);
                rectF0.union(rectF1);
            }
        }
    }

    public List getContents() {
        return this.h;
    }

    @Override  // n2.f, n2.o
    public String getName() {
        return this.f;
    }

    @Override  // n2.o
    public Path getPath() {
        Matrix matrix0 = this.c;
        matrix0.reset();
        w w0 = this.k;
        if(w0 != null) {
            matrix0.set(w0.getMatrix());
        }
        Path path0 = this.d;
        path0.reset();
        if(this.g) {
            return path0;
        }
        ArrayList arrayList0 = this.h;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            d d0 = (d)arrayList0.get(v);
            if(d0 instanceof o) {
                path0.addPath(((o)d0).getPath(), matrix0);
            }
        }
        return path0;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.i.invalidateSelf();
    }

    @Override  // q2.f
    public void resolveKeyPath(q2.e e0, int v, List list0, q2.e e1) {
        if(!e0.matches(this.getName(), v) && !"__container".equals(this.getName())) {
            return;
        }
        if(!"__container".equals(this.getName())) {
            e1 = e1.addKey(this.getName());
            if(e0.fullyResolvesTo(this.getName(), v)) {
                list0.add(e1.resolve(this));
            }
        }
        if(e0.propagateToChildren(this.getName(), v)) {
            int v1 = e0.incrementDepthBy(this.getName(), v);
            for(int v2 = 0; true; ++v2) {
                ArrayList arrayList0 = this.h;
                if(v2 >= arrayList0.size()) {
                    break;
                }
                d d0 = (d)arrayList0.get(v2);
                if(d0 instanceof q2.f) {
                    ((q2.f)d0).resolveKeyPath(e0, v1 + v, list0, e1);
                }
            }
        }
    }

    @Override  // n2.f, n2.o
    public void setContents(List list0, List list1) {
        ArrayList arrayList0 = this.h;
        ArrayList arrayList1 = new ArrayList(arrayList0.size() + list0.size());
        arrayList1.addAll(list0);
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            d d0 = (d)arrayList0.get(v);
            d0.setContents(arrayList1, arrayList0.subList(0, v));
            arrayList1.add(d0);
        }
    }
}

