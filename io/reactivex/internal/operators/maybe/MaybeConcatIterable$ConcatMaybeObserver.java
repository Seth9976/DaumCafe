package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.q;
import v7.t;
import v7.w;

final class MaybeConcatIterable.ConcatMaybeObserver extends AtomicInteger implements d, t {
    final AtomicReference current;
    final SequentialDisposable disposables;
    final c downstream;
    long produced;
    final AtomicLong requested;
    private static final long serialVersionUID = 3520831347801429610L;
    final Iterator sources;

    public MaybeConcatIterable.ConcatMaybeObserver(c c0, Iterator iterator0) {
        super();
        this.downstream = c0;
        this.sources = iterator0;
        this.requested = new AtomicLong();
        this.disposables = new SequentialDisposable();
        this.current = new AtomicReference(NotificationLite.COMPLETE);
    }

    @Override  // oe.d
    public void cancel() {
        this.disposables.dispose();
    }

    public void drain() {
        w w0;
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
                        try {
                            if(this.sources.hasNext()) {
                                goto label_25;
                            }
                            else {
                                goto label_34;
                            }
                            continue;
                        }
                        catch(Throwable throwable0) {
                            io.reactivex.exceptions.c.throwIfFatal(throwable0);
                            c0.onError(throwable0);
                            return;
                        }
                        try {
                        label_25:
                            Object object1 = this.sources.next();
                            w0 = (w)N.requireNonNull(object1, "The source Iterator returned a null MaybeSource");
                        }
                        catch(Throwable throwable1) {
                            io.reactivex.exceptions.c.throwIfFatal(throwable1);
                            c0.onError(throwable1);
                            return;
                        }
                        ((q)w0).subscribe(this);
                        continue;
                    label_34:
                        c0.onComplete();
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
        this.downstream.onError(throwable0);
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

