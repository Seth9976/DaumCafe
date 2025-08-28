package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableDebounce.DebounceSubscriber extends AtomicLong implements d, o {
    final A7.o debounceSelector;
    final AtomicReference debouncer;
    boolean done;
    final c downstream;
    volatile long index;
    private static final long serialVersionUID = 0x5D5776FD7E6AE27FL;
    d upstream;

    public FlowableDebounce.DebounceSubscriber(c c0, A7.o o0) {
        super();
        this.debouncer = new AtomicReference();
        this.downstream = c0;
        this.debounceSelector = o0;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.debouncer);
    }

    public void emit(long v, Object object0) {
        if(v == this.index) {
            if(this.get() != 0L) {
                this.downstream.onNext(object0);
                io.reactivex.internal.util.c.produced(this, 1L);
                return;
            }
            this.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not deliver value due to lack of requests");
            this.downstream.onError(missingBackpressureException0);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        b b0 = (b)this.debouncer.get();
        if(!DisposableHelper.isDisposed(b0)) {
            if(((f0)b0) != null) {
                ((f0)b0).a();
            }
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.debouncer);
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        oe.b b1;
        if(this.done) {
            return;
        }
        long v = this.index + 1L;
        this.index = v;
        b b0 = (b)this.debouncer.get();
        if(b0 != null) {
            b0.dispose();
        }
        try {
            b1 = (oe.b)N.requireNonNull(this.debounceSelector.apply(object0), "The publisher supplied is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.cancel();
            this.downstream.onError(throwable0);
            return;
        }
        f0 f00 = new f0(this, v, object0);
        AtomicReference atomicReference0 = this.debouncer;
        do {
            if(atomicReference0.compareAndSet(b0, f00)) {
                b1.subscribe(f00);
                return;
            }
        }
        while(atomicReference0.get() == b0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this, v);
        }
    }
}

