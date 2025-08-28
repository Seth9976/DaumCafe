package io.reactivex.internal.operators.parallel;

import A7.c;
import A7.g;
import E7.a;

public final class f extends a {
    public final a a;
    public final g b;
    public final c c;

    public f(a a0, g g0, c c0) {
        super();
        this.a = a0;
        this.b = g0;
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
            g g0 = this.b;
            arr_c1[v] = c0 instanceof C7.a ? new d(((C7.a)c0), g0, c1) : new e(c0, g0, c1);
        }
        this.a.subscribe(arr_c1);
    }
}

