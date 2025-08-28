package io.reactivex.internal.operators.flowable;

import oe.c;

final class FlowableCreate.MissingEmitter extends FlowableCreate.BaseEmitter {
    private static final long serialVersionUID = 0x34699B00190316F1L;

    public FlowableCreate.MissingEmitter(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onNext(Object object0) {
        if(this.isCancelled()) {
            return;
        }
        if(object0 != null) {
            this.downstream.onNext(object0);
            do {
                long v = this.get();
            }
            while(v != 0L && !this.compareAndSet(v, v - 1L));
            return;
        }
        this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
    }
}

