package o2;

import android.graphics.Path;
import java.util.List;
import n2.t;
import n2.v;
import s2.n;
import w2.i;
import x2.a;
import x2.c;

public final class s extends f {
    public final n i;
    public final Path j;
    public Path k;
    public Path l;
    public List m;

    public s(List list0) {
        super(list0);
        this.i = new n();
        this.j = new Path();
    }

    public Path getValue(a a0, float f) {
        n n0 = (n)a0.startValue;
        n n1 = (n)a0.endValue;
        n n2 = this.i;
        n2.interpolateBetween(n0, (n1 == null ? n0 : n1), f);
        List list0 = this.m;
        if(list0 != null) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                n2 = ((t)(((v)this.m.get(v)))).modifyShape(n2);
            }
        }
        Path path0 = this.j;
        i.getPathFromData(n2, path0);
        if(this.e != null) {
            if(this.k == null) {
                this.k = new Path();
                this.l = new Path();
            }
            i.getPathFromData(n0, this.k);
            if(n1 != null) {
                i.getPathFromData(n1, this.l);
            }
            c c0 = this.e;
            float f1 = (float)a0.endFrame;
            Path path1 = this.k;
            return n1 == null ? ((Path)c0.getValueInternal(a0.startFrame, f1, path1, path1, f, this.d(), this.getProgress())) : ((Path)c0.getValueInternal(a0.startFrame, f1, path1, this.l, f, this.d(), this.getProgress()));
        }
        return path0;
    }

    @Override  // o2.f
    public Object getValue(a a0, float f) {
        return this.getValue(a0, f);
    }

    public void setShapeModifiers(List list0) {
        this.m = list0;
    }
}

