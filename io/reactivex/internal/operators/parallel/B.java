package io.reactivex.internal.operators.parallel;

import A7.o;
import E7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.operators.flowable.T;
import io.reactivex.internal.util.ErrorMode;
import oe.c;

public final class b extends a {
    public final a a;
    public final o b;
    public final int c;
    public final ErrorMode d;

    public b(a a0, o o0, int v, ErrorMode errorMode0) {
        super();
        this.a = a0;
        this.b = (o)N.requireNonNull(o0, "mapper");
        this.c = v;
        this.d = (ErrorMode)N.requireNonNull(errorMode0, "errorMode");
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
            arr_c1[v] = T.subscribe(arr_c[v], this.b, this.c, this.d);
        }
        this.a.subscribe(arr_c1);
    }
}

