package io.reactivex.internal.operators.parallel;

import E7.a;
import oe.b;
import oe.c;

public final class s extends a {
    public final b a;
    public final int b;
    public final int c;

    public s(b b0, int v, int v1) {
        super();
        this.a = b0;
        this.b = v;
        this.c = v1;
    }

    @Override  // E7.a
    public int parallelism() {
        return this.b;
    }

    @Override  // E7.a
    public void subscribe(c[] arr_c) {
        if(!this.a(arr_c)) {
            return;
        }
        ParallelFromPublisher.ParallelDispatcher parallelFromPublisher$ParallelDispatcher0 = new ParallelFromPublisher.ParallelDispatcher(arr_c, this.c);
        this.a.subscribe(parallelFromPublisher$ParallelDispatcher0);
    }
}

