package io.reactivex.internal.operators.parallel;

import A7.c;
import A7.q;
import E7.a;

public final class o extends a {
    public final a a;
    public final q b;
    public final c c;

    public o(a a0, q q0, c c0) {
        super();
        this.a = a0;
        this.b = q0;
        this.c = c0;
    }

    @Override  // E7.a
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override  // E7.a
    public void subscribe(oe.c[] arr_c) {
        if(!this.a(arr_c)) {
            return;
        }
        oe.c[] arr_c1 = new oe.c[arr_c.length];
        for(int v = 0; v < arr_c.length; ++v) {
            oe.c c0 = arr_c[v];
            c c1 = this.c;
            q q0 = this.b;
            arr_c1[v] = c0 instanceof C7.a ? new m(((C7.a)c0), q0, c1) : new n(c0, q0, c1);
        }
        this.a.subscribe(arr_c1);
    }
}

