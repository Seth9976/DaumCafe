package io.reactivex.internal.operators.flowable;

import oe.c;

abstract class FlowableCreate.NoOverflowBaseAsyncEmitter extends FlowableCreate.BaseEmitter {
    private static final long serialVersionUID = 0x3948BA7D6479D0D1L;

    public FlowableCreate.NoOverflowBaseAsyncEmitter(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public final void onNext(Object object0) {
        if(this.isCancelled()) {
            return;
        }
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        if(this.get() != 0L) {
            this.downstream.onNext(object0);
            io.reactivex.internal.util.c.produced(this, 1L);
            return;
        }
        this.onOverflow();
    }

    public abstract void onOverflow();
}

