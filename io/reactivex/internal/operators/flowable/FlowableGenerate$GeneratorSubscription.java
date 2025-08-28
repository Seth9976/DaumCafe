package io.reactivex.internal.operators.flowable;

import A7.g;
import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.i;

final class FlowableGenerate.GeneratorSubscription extends AtomicLong implements d, i {
    volatile boolean cancelled;
    final g disposeState;
    final c downstream;
    final A7.c generator;
    boolean hasNext;
    private static final long serialVersionUID = 0x68FFC50B57428478L;
    Object state;
    boolean terminate;

    public FlowableGenerate.GeneratorSubscription(c c0, A7.c c1, g g0, Object object0) {
        super();
        this.downstream = c0;
        this.generator = c1;
        this.disposeState = g0;
        this.state = object0;
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            if(io.reactivex.internal.util.c.add(this, 1L) == 0L) {
                Object object0 = this.state;
                this.state = null;
                this.dispose(object0);
            }
        }
    }

    private void dispose(Object object0) {
        try {
            this.disposeState.accept(object0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            a.onError(throwable0);
        }
    }

    @Override  // v7.i
    public void onComplete() {
        if(!this.terminate) {
            this.terminate = true;
            this.downstream.onComplete();
        }
    }

    @Override  // v7.i
    public void onError(Throwable throwable0) {
        if(this.terminate) {
            a.onError(throwable0);
            return;
        }
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.terminate = true;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.i
    public void onNext(Object object0) {
        if(!this.terminate) {
            if(this.hasNext) {
                this.onError(new IllegalStateException("onNext already called in this generate turn"));
                return;
            }
            if(object0 == null) {
                this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            this.hasNext = true;
            this.downstream.onNext(object0);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(!SubscriptionHelper.validate(v)) {
            return;
        }
        if(io.reactivex.internal.util.c.add(this, v) != 0L) {
            return;
        }
        Object object0 = this.state;
        A7.c c0 = this.generator;
        do {
            long v1 = 0L;
            while(true) {
                if(v1 == v) {
                    long v2 = this.get();
                    if(v1 == v2) {
                        break;
                    }
                    v = v2;
                }
                else {
                    if(this.cancelled) {
                        this.state = null;
                        this.dispose(object0);
                        return;
                    }
                    try {
                        this.hasNext = false;
                        object0 = c0.apply(object0, this);
                    }
                    catch(Throwable throwable0) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        this.cancelled = true;
                        this.state = null;
                        this.onError(throwable0);
                        this.dispose(object0);
                        return;
                    }
                    if(this.terminate) {
                        this.cancelled = true;
                        this.state = null;
                        this.dispose(object0);
                        return;
                    }
                    ++v1;
                }
            }
            this.state = object0;
            v = this.addAndGet(-v1);
        }
        while(v != 0L);
    }
}

