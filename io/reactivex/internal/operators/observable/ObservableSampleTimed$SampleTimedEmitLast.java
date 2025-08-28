package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;
import v7.M;

final class ObservableSampleTimed.SampleTimedEmitLast extends ObservableSampleTimed.SampleTimedObserver {
    private static final long serialVersionUID = 0x9CE9A3CC07000B6DL;
    final AtomicInteger wip;

    public ObservableSampleTimed.SampleTimedEmitLast(H h0, long v, TimeUnit timeUnit0, M m0) {
        super(h0, v, timeUnit0, m0);
        this.wip = new AtomicInteger(1);
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedObserver
    public void complete() {
        this.emit();
        if(this.wip.decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    @Override
    public void run() {
        if(this.wip.incrementAndGet() == 2) {
            this.emit();
            if(this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
    }
}

