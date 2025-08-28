package androidx.compose.foundation.lazy.staggeredgrid;

import U7.p;
import g0.c;
import g0.d;
import g0.e;
import kotlin.jvm.internal.A;

public final class x implements a {
    public final p a;
    public long b;
    public float c;
    public y d;

    public x(p p0) {
        super();
        this.a = p0;
        this.b = d.Constraints$default(0, 0, 0, 0, 15, null);
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.a
    public y invoke-0kLqBqw(e e0, long v) {
        if(this.d != null && c.equals-impl0(this.b, v) && this.c == e0.getDensity()) {
            y y0 = this.d;
            A.checkNotNull(y0);
            return y0;
        }
        this.b = v;
        this.c = e0.getDensity();
        c c0 = c.box-impl(v);
        y y1 = (y)this.a.invoke(e0, c0);
        this.d = y1;
        return y1;
    }
}

