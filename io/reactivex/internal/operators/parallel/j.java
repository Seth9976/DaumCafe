package io.reactivex.internal.operators.parallel;

import A7.q;
import E7.a;
import oe.c;

public final class j extends a {
    public final a a;
    public final q b;

    public j(a a0, q q0) {
        super();
        this.a = a0;
        this.b = q0;
    }

    @Override  // E7.a
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override  // E7.a
    public void subscribe(c[] arr_c) {
        if(!this.a(arr_c)) {
            return;
        }
        c[] arr_c1 = new c[arr_c.length];
        for(int v = 0; v < arr_c.length; ++v) {
            c c0 = arr_c[v];
            q q0 = this.b;
            arr_c1[v] = c0 instanceof C7.a ? new h(((C7.a)c0), q0) : new i(c0, q0);
        }
        this.a.subscribe(arr_c1);
    }
}

