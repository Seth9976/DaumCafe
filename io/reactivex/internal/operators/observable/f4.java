package io.reactivex.internal.operators.observable;

import io.reactivex.subjects.l;

public final class f4 implements Runnable {
    public final l b;
    public final h4 c;

    public f4(h4 h40, l l0) {
        super();
        this.c = h40;
        this.b = l0;
    }

    @Override
    public void run() {
        h4 h40 = this.c;
        h40.getClass();
        g4 g40 = new g4(this.b, false);
        h40.d.offer(g40);
        if(h40.enter()) {
            h40.G();
        }
    }
}

