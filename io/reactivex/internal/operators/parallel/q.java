package io.reactivex.internal.operators.parallel;

import E7.a;
import oe.b;
import oe.c;

public final class q extends a {
    public final b[] a;

    public q(b[] arr_b) {
        super();
        this.a = arr_b;
    }

    @Override  // E7.a
    public int parallelism() {
        return this.a.length;
    }

    @Override  // E7.a
    public void subscribe(c[] arr_c) {
        if(!this.a(arr_c)) {
            return;
        }
        for(int v = 0; v < arr_c.length; ++v) {
            this.a[v].subscribe(arr_c[v]);
        }
    }
}

