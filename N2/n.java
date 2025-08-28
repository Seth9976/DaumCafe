package n2;

import android.graphics.Matrix;
import android.graphics.Path.Op;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import o2.w;
import s2.i;

public final class n implements k, o {
    public final Path a;
    public final Path b;
    public final Path c;
    public final String d;
    public final ArrayList e;
    public final i f;

    public n(i i0) {
        super();
        this.a = new Path();
        this.b = new Path();
        this.c = new Path();
        this.e = new ArrayList();
        this.d = i0.getName();
        this.f = i0;
    }

    public final void a(Path.Op path$Op0) {
        Matrix matrix1;
        Matrix matrix0;
        Path path0 = this.b;
        path0.reset();
        Path path1 = this.a;
        path1.reset();
        ArrayList arrayList0 = this.e;
        for(int v = arrayList0.size() - 1; v >= 1; --v) {
            o o0 = (o)arrayList0.get(v);
            if(o0 instanceof e) {
                e e0 = (e)o0;
                ArrayList arrayList1 = (ArrayList)e0.a();
                for(int v1 = arrayList1.size() - 1; v1 >= 0; --v1) {
                    Path path2 = ((o)arrayList1.get(v1)).getPath();
                    w w0 = e0.k;
                    if(w0 == null) {
                        matrix0 = e0.c;
                        matrix0.reset();
                    }
                    else {
                        matrix0 = w0.getMatrix();
                    }
                    path2.transform(matrix0);
                    path0.addPath(path2);
                }
            }
            else {
                path0.addPath(o0.getPath());
            }
        }
        o o1 = (o)arrayList0.get(0);
        if(o1 instanceof e) {
            List list0 = ((e)o1).a();
            for(int v2 = 0; v2 < ((ArrayList)list0).size(); ++v2) {
                Path path3 = ((o)((ArrayList)list0).get(v2)).getPath();
                w w1 = ((e)o1).k;
                if(w1 == null) {
                    matrix1 = ((e)o1).c;
                    matrix1.reset();
                }
                else {
                    matrix1 = w1.getMatrix();
                }
                path3.transform(matrix1);
                path1.addPath(path3);
            }
        }
        else {
            path1.set(o1.getPath());
        }
        this.c.op(path1, path0, path$Op0);
    }

    @Override  // n2.k
    public void absorbContent(ListIterator listIterator0) {
        while(listIterator0.hasPrevious() && listIterator0.previous() != this) {
        }
        while(listIterator0.hasPrevious()) {
            d d0 = (d)listIterator0.previous();
            if(d0 instanceof o) {
                this.e.add(((o)d0));
                listIterator0.remove();
            }
        }
    }

    @Override  // n2.o
    public String getName() {
        return this.d;
    }

    @Override  // n2.o
    public Path getPath() {
        Path path0 = this.c;
        path0.reset();
        i i0 = this.f;
        if(i0.isHidden()) {
            return path0;
        }
        switch(m.a[i0.getMode().ordinal()]) {
            case 1: {
                for(int v = 0; true; ++v) {
                    ArrayList arrayList0 = this.e;
                    if(v >= arrayList0.size()) {
                        break;
                    }
                    path0.addPath(((o)arrayList0.get(v)).getPath());
                }
                return path0;
            }
            case 2: {
                this.a(Path.Op.UNION);
                return path0;
            }
            case 3: {
                this.a(Path.Op.REVERSE_DIFFERENCE);
                return path0;
            }
            case 4: {
                this.a(Path.Op.INTERSECT);
                return path0;
            }
            case 5: {
                this.a(Path.Op.XOR);
                return path0;
            }
            default: {
                return path0;
            }
        }
    }

    @Override  // n2.o
    public void setContents(List list0, List list1) {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.e;
            if(v >= arrayList0.size()) {
                break;
            }
            ((o)arrayList0.get(v)).setContents(list0, list1);
        }
    }
}

