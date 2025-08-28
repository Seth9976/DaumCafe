package io.reactivex.internal.operators.parallel;

import A7.o;
import E7.a;
import io.reactivex.internal.operators.flowable.R0;
import oe.c;

public final class p extends a {
    public final a a;
    public final o b;
    public final boolean c;
    public final int d;
    public final int e;

    public p(a a0, o o0, boolean z, int v, int v1) {
        super();
        this.a = a0;
        this.b = o0;
        this.c = z;
        this.d = v;
        this.e = v1;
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
            arr_c1[v] = R0.subscribe(arr_c[v], this.b, this.c, this.d, this.e);
        }
        this.a.subscribe(arr_c1);
    }
}

