package pe;

import v7.A;
import v7.H;
import w6.a;

public final class b extends A {
    public final int b;
    public final A c;

    public b(A a0, int v) {
        this.b = v;
        super();
        this.c = a0;
    }

    public b(a a0) {
        this.b = 2;
        this.c = a0;
        super();
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        switch(this.b) {
            case 0: {
                pe.a a0 = new pe.a(h0);
                this.c.subscribe(a0);
                return;
            }
            case 1: {
                g g0 = new g(h0);
                this.c.subscribe(g0);
                return;
            }
            default: {
                ((a)this.c).d(h0);
            }
        }
    }
}

