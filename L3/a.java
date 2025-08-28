package l3;

import Q3.J;
import c3.i;
import f3.E;
import f3.I;
import f3.u;
import g3.f;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import m3.r;
import n3.d;
import o3.b;

public final class a implements c {
    public final r a;
    public final Executor b;
    public final f c;
    public final d d;
    public final b e;
    public static final Logger f;

    static {
        a.f = Logger.getLogger(I.class.getName());
    }

    public a(Executor executor0, f f0, r r0, d d0, b b0) {
        super();
        this.b = executor0;
        this.c = f0;
        this.a = r0;
        this.d = d0;
        this.e = b0;
    }

    @Override  // l3.c
    public void schedule(E e0, u u0, i i0) {
        J j0 = new J(5, this, e0, i0, u0);
        this.b.execute(j0);
    }
}

