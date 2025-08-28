package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.q;
import v7.t;
import v7.w;

final class MaybeConcatArrayDelayError.ConcatMaybeObserver extends AtomicInteger implements d, t {
    final AtomicReference current;
    final SequentialDisposable disposables;
    final c downstream;
    final AtomicThrowable errors;
    int index;
    long produced;
    final AtomicLong requested;
    private static final long serialVersionUID = 3520831347801429610L;
    final w[] sources;

    public MaybeConcatArrayDelayError.ConcatMaybeObserver(c c0, w[] arr_w) {
        super();
        this.downstream = c0;
        this.sources = arr_w;
        this.requested = new AtomicLong();
        this.disposables = new SequentialDisposable();
        this.current = new AtomicReference(NotificationLite.COMPLETE);
        this.errors = new AtomicThrowable();
    }

    @Override  // oe.d
    public void cancel() {
        this.disposables.dispose();
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference0 = this.current;
        c c0 = this.downstream;
        SequentialDisposable sequentialDisposable0 = this.disposables;
        do {
            if(sequentialDisposable0.isDisposed()) {
                atomicReference0.lazySet(null);
                return;
            }
            Object object0 = atomicReference0.get();
            if(object0 != null) {
                if(object0 == NotificationLite.COMPLETE) {
                    atomicReference0.lazySet(null);
                label_18:
                    if(!sequentialDisposable0.isDisposed()) {
                        int v1 = this.index;
                        w[] arr_w = this.sources;
                        if(v1 == arr_w.length) {
                            if(((Throwable)this.errors.get()) != null) {
                                c0.onError(this.errors.terminate());
                                return;
                            }
                            c0.onComplete();
                            return;
                        }
                        this.index = v1 + 1;
                        ((q)arr_w[v1]).subscribe(this);
                    }
                }
                else {
                    long v = this.produced;
                    if(v != this.requested.get()) {
                        this.produced = v + 1L;
                        atomicReference0.lazySet(null);
                        c0.onNext(object0);
                        goto label_18;
                    }
                }
            }
        }
        while(this.decrementAndGet() != 0);
    }

    @Override  // v7.t
    public void onComplete() {
        this.current.lazySet(NotificationLite.COMPLETE);
        this.drain();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.current.lazySet(NotificationLite.COMPLETE);
        if(this.errors.addThrowable(throwable0)) {
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        this.disposables.replace(b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.current.lazySet(object0);
        this.drain();
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }
}

