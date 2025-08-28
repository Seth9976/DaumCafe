package h4;

import j4.a;

public final class r extends v {
    public final String b;
    public final N c;
    public final int d;
    public final int e;
    public final boolean f;

    public r(String s) {
        this(s, null);
    }

    public r(String s, int v, int v1, boolean z) {
        this(s, null, v, v1, z);
    }

    public r(String s, N n0) {
        this(s, n0, 8000, 8000, false);
    }

    public r(String s, N n0, int v, int v1, boolean z) {
        super();
        this.b = a.checkNotEmpty(s);
        this.c = n0;
        this.d = v;
        this.e = v1;
        this.f = z;
    }

    @Override  // h4.v
    public final q a(x x0) {
        q q0 = new q(this.b, this.d, this.e, this.f, x0);
        N n0 = this.c;
        if(n0 != null) {
            q0.addTransferListener(n0);
        }
        return q0;
    }
}

