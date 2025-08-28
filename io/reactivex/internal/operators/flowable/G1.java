package io.reactivex.internal.operators.flowable;

import A7.g;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class g1 implements g {
    public final ConcurrentLinkedQueue b;

    public g1(ConcurrentLinkedQueue concurrentLinkedQueue0) {
        super();
        this.b = concurrentLinkedQueue0;
    }

    public void accept(h1 h10) {
        this.b.offer(h10);
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((h1)object0));
    }
}

