package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import oe.c;

final class FlowableCreate.ErrorAsyncEmitter extends FlowableCreate.NoOverflowBaseAsyncEmitter {
    private static final long serialVersionUID = 0x4B43427A9C2E580L;

    public FlowableCreate.ErrorAsyncEmitter(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
    public void onOverflow() {
        this.onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
    }
}

