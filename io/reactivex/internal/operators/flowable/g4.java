package io.reactivex.internal.operators.flowable;

import io.reactivex.processors.l;

public final class g4 implements Runnable {
    public final l b;
    public final i4 c;

    public g4(i4 i40, l l0) {
        super();
        this.c = i40;
        this.b = l0;
    }

    @Override
    public void run() {
        i4 i40 = this.c;
        i40.getClass();
        h4 h40 = new h4(this.b, false);
        i40.e.offer(h40);
        if(i40.enter()) {
            i40.G();
        }
    }
}

