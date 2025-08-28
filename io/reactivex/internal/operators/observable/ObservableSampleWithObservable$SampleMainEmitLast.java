package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableSampleWithObservable.SampleMainEmitLast extends ObservableSampleWithObservable.SampleMainObserver {
    volatile boolean done;
    private static final long serialVersionUID = 0xD5F42546ACF217D7L;
    final AtomicInteger wip;

    public ObservableSampleWithObservable.SampleMainEmitLast(H h0, F f0) {
        super(h0, f0);
        this.wip = new AtomicInteger();
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
    public void completion() {
        this.done = true;
        if(this.wip.getAndIncrement() == 0) {
            this.emit();
            this.downstream.onComplete();
        }
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
    public void run() {
        if(this.wip.getAndIncrement() == 0) {
            while(true) {
                boolean z = this.done;
                this.emit();
                if(z) {
                    this.downstream.onComplete();
                    return;
                }
                if(this.wip.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }
}

