package io.reactivex.internal.operators.parallel;

import E7.a;
import oe.c;
import v7.j;

public final class t extends j {
    public final a c;
    public final int d;
    public final boolean e;

    public t(a a0, int v, boolean z) {
        super();
        this.c = a0;
        this.d = v;
        this.e = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        int v = this.d;
        a a0 = this.c;
        ParallelJoin.JoinSubscriptionDelayError parallelJoin$JoinSubscriptionDelayError0 = this.e ? new ParallelJoin.JoinSubscriptionDelayError(c0, a0.parallelism(), v) : new ParallelJoin.JoinSubscription(c0, a0.parallelism(), v);
        c0.onSubscribe(parallelJoin$JoinSubscriptionDelayError0);
        a0.subscribe(parallelJoin$JoinSubscriptionDelayError0.subscribers);
    }
}

