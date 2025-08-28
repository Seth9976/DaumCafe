package m3;

import gb.m;
import java.util.concurrent.Executor;
import n3.d;
import o3.b;

public final class p {
    public final Executor a;
    public final d b;
    public final r c;
    public final b d;

    public p(Executor executor0, d d0, r r0, b b0) {
        super();
        this.a = executor0;
        this.b = d0;
        this.c = r0;
        this.d = b0;
    }

    public void ensureContextsScheduled() {
        m m0 = new m(this, 5);
        this.a.execute(m0);
    }
}

