package i4;

import h4.f;
import h4.h;
import h4.i;
import h4.t;

public final class g implements h {
    public final b a;
    public final h b;
    public final h c;
    public final int d;
    public final f e;
    public final k f;

    public g(b b0, h h0) {
        this(b0, h0, 0);
    }

    public g(b b0, h h0, int v) {
        this(b0, h0, new t(), new d(b0, 0x500000L), v, null);
    }

    public g(b b0, h h0, h h1, f f0, int v, e e0) {
        this(b0, h0, h1, f0, v, e0, null);
    }

    public g(b b0, h h0, h h1, f f0, int v, e e0, k k0) {
        super();
        this.a = b0;
        this.b = h0;
        this.c = h1;
        this.e = f0;
        this.d = v;
        this.f = k0;
    }

    @Override  // h4.h
    public i createDataSource() {
        return this.createDataSource();
    }

    public i4.f createDataSource() {
        i i0 = this.b.createDataSource();
        i i1 = this.c.createDataSource();
        f f0 = this.e;
        if(f0 == null) {
            return new i4.f(this.a, i0, i1, null, this.d, null, this.f);
        }
        h4.g g0 = ((d)f0).createDataSink();
        return new i4.f(this.a, i0, i1, g0, this.d, null, this.f);
    }
}

