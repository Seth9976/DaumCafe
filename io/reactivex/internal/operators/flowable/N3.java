package io.reactivex.internal.operators.flowable;

import oe.d;

public final class n3 implements Runnable {
    public final d b;
    public final long c;

    public n3(long v, d d0) {
        super();
        this.b = d0;
        this.c = v;
    }

    @Override
    public void run() {
        this.b.request(this.c);
    }
}

