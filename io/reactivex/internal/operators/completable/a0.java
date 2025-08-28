package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.a;
import io.reactivex.internal.util.h;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.d;
import v7.g;

public final class a0 implements Runnable {
    public final AtomicBoolean b;
    public final a c;
    public final d d;
    public final c0 e;

    public a0(c0 c00, AtomicBoolean atomicBoolean0, a a0, d d0) {
        super();
        this.e = c00;
        this.b = atomicBoolean0;
        this.c = a0;
        this.d = d0;
    }

    @Override
    public void run() {
        if(this.b.compareAndSet(false, true)) {
            this.c.clear();
            c0 c00 = this.e;
            g g0 = c00.f;
            if(g0 == null) {
                TimeoutException timeoutException0 = new TimeoutException(h.timeoutMessage(c00.c, c00.d));
                this.d.onError(timeoutException0);
                return;
            }
            g0.subscribe(new Z(this));
        }
    }
}

