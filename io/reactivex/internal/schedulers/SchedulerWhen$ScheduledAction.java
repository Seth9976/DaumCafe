package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.L;
import v7.d;

abstract class SchedulerWhen.ScheduledAction extends AtomicReference implements b {
    public SchedulerWhen.ScheduledAction() {
        super(E.g);
    }

    public void call(L l0, d d0) {
        b b0 = (b)this.get();
        if(b0 == E.h) {
            return;
        }
        D d1 = E.g;
        if(b0 != d1) {
            return;
        }
        b b1 = this.callActual(l0, d0);
        if(!this.compareAndSet(d1, b1)) {
            b1.dispose();
        }
    }

    public abstract b callActual(L arg1, d arg2);

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        b b1;
        b b0 = E.h;
        do {
            b1 = (b)this.get();
            if(b1 == E.h) {
                return;
            }
        }
        while(!this.compareAndSet(b1, b0));
        if(b1 != E.g) {
            b1.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return ((b)this.get()).isDisposed();
    }
}

