package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableOnErrorNext.OnErrorNextSubscriber extends SubscriptionArbiter implements o {
    final boolean allowFatal;
    boolean done;
    final c downstream;
    final A7.o nextSupplier;
    boolean once;
    long produced;
    private static final long serialVersionUID = 0x3865630F1B3455E1L;

    public FlowableOnErrorNext.OnErrorNextSubscriber(c c0, A7.o o0, boolean z) {
        super(false);
        this.downstream = c0;
        this.nextSupplier = o0;
        this.allowFatal = z;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.once = true;
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        long v;
        b b0;
        if(this.once) {
            if(this.done) {
                a.onError(throwable0);
                return;
            }
            this.downstream.onError(throwable0);
            return;
        }
        this.once = true;
        if(this.allowFatal && !(throwable0 instanceof Exception)) {
            this.downstream.onError(throwable0);
            return;
        }
        try {
            b0 = (b)N.requireNonNull(this.nextSupplier.apply(throwable0), "The nextSupplier returned a null Publisher");
            v = this.produced;
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
        if(v != 0L) {
            this.produced(v);
        }
        b0.subscribe(this);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(!this.once) {
            ++this.produced;
        }
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        this.setSubscription(d0);
    }
}

