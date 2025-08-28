package io.reactivex.internal.subscribers;

import A7.a;
import A7.g;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.e;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

public final class BoundedSubscriber extends AtomicReference implements b, e, d, o {
    final int bufferSize;
    int consumed;
    final int limit;
    final a onComplete;
    final g onError;
    final g onNext;
    final g onSubscribe;
    private static final long serialVersionUID = 0x9B5ED57B794EA334L;

    public BoundedSubscriber(g g0, g g1, a a0, g g2, int v) {
        super();
        this.onNext = g0;
        this.onError = g1;
        this.onComplete = a0;
        this.onSubscribe = g2;
        this.bufferSize = v;
        this.limit = v - (v >> 2);
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancel();
    }

    @Override  // io.reactivex.observers.e
    public boolean hasCustomOnError() {
        return this.onError != L.ON_ERROR_MISSING;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        Object object0 = this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(object0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            try {
                this.onComplete.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        Object object0 = this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(object0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            try {
                this.onError.accept(throwable0);
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                F7.a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
            }
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.isDisposed()) {
            try {
                this.onNext.accept(object0);
                int v = this.consumed + 1;
                if(v == this.limit) {
                    this.consumed = 0;
                    ((d)this.get()).request(((long)this.limit));
                    return;
                }
                this.consumed = v;
                return;
            }
            catch(Throwable throwable0) {
            }
            c.throwIfFatal(throwable0);
            ((d)this.get()).cancel();
            this.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            try {
                this.onSubscribe.accept(this);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                d0.cancel();
                this.onError(throwable0);
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        ((d)this.get()).request(v);
    }
}

