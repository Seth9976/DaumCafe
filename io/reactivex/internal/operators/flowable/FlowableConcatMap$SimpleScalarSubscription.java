package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;
import oe.c;
import oe.d;

final class FlowableConcatMap.SimpleScalarSubscription extends AtomicBoolean implements d {
    final c downstream;
    final Object value;

    public FlowableConcatMap.SimpleScalarSubscription(Object object0, c c0) {
        super();
        this.value = object0;
        this.downstream = c0;
    }

    @Override  // oe.d
    public void cancel() {
    }

    @Override  // oe.d
    public void request(long v) {
        if(v > 0L && this.compareAndSet(false, true)) {
            this.downstream.onNext(this.value);
            this.downstream.onComplete();
        }
    }
}

