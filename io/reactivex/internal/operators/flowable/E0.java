package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import oe.c;
import v7.j;
import v7.m;

public final class e0 extends j {
    public final BackpressureStrategy c;

    public e0(m m0, BackpressureStrategy backpressureStrategy0) {
        super();
        this.c = backpressureStrategy0;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        FlowableCreate.MissingEmitter flowableCreate$MissingEmitter0;
        switch(d0.a[this.c.ordinal()]) {
            case 1: {
                flowableCreate$MissingEmitter0 = new FlowableCreate.MissingEmitter(c0);
                break;
            }
            case 2: {
                flowableCreate$MissingEmitter0 = new FlowableCreate.ErrorAsyncEmitter(c0);
                break;
            }
            case 3: {
                flowableCreate$MissingEmitter0 = new FlowableCreate.DropAsyncEmitter(c0);
                break;
            }
            case 4: {
                flowableCreate$MissingEmitter0 = new FlowableCreate.LatestAsyncEmitter(c0);
                break;
            }
            default: {
                flowableCreate$MissingEmitter0 = new FlowableCreate.BufferAsyncEmitter(c0, j.bufferSize());
            }
        }
        c0.onSubscribe(flowableCreate$MissingEmitter0);
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            flowableCreate$MissingEmitter0.onError(throwable0);
        }
    }
}

