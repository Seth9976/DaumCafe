package androidx.compose.foundation.lazy.grid;

import U7.p;
import g0.c;
import g0.d;
import g0.e;
import kotlin.jvm.internal.A;

public final class f implements E {
    public final p a;
    public long b;
    public float c;
    public D d;

    public f(p p0) {
        super();
        this.a = p0;
        this.b = d.Constraints$default(0, 0, 0, 0, 15, null);
    }

    @Override  // androidx.compose.foundation.lazy.grid.E
    public D invoke-0kLqBqw(e e0, long v) {
        if(this.d != null && c.equals-impl0(this.b, v) && this.c == e0.getDensity()) {
            D d0 = this.d;
            A.checkNotNull(d0);
            return d0;
        }
        this.b = v;
        this.c = e0.getDensity();
        c c0 = c.box-impl(v);
        D d1 = (D)this.a.invoke(e0, c0);
        this.d = d1;
        return d1;
    }
}

