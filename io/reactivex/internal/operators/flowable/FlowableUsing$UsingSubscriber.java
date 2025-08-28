package io.reactivex.internal.operators.flowable;

import A7.g;
import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oe.c;
import oe.d;
import v7.o;

final class FlowableUsing.UsingSubscriber extends AtomicBoolean implements d, o {
    final g disposer;
    final c downstream;
    final boolean eager;
    final Object resource;
    private static final long serialVersionUID = 0x51F0E7A17ED319A6L;
    d upstream;

    public FlowableUsing.UsingSubscriber(c c0, Object object0, g g0, boolean z) {
        super();
        this.downstream = c0;
        this.resource = object0;
        this.disposer = g0;
        this.eager = z;
    }

    @Override  // oe.d
    public void cancel() {
        this.disposeAfter();
        this.upstream.cancel();
    }

    public void disposeAfter() {
        if(this.compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                a.onError(throwable0);
            }
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.eager) {
            if(this.compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    this.downstream.onError(throwable0);
                    return;
                }
            }
            this.upstream.cancel();
            this.downstream.onComplete();
            return;
        }
        this.downstream.onComplete();
        this.upstream.cancel();
        this.disposeAfter();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.eager) {
            if(this.compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                    goto label_7;
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                }
            }
            else {
            label_7:
                throwable1 = null;
            }
            this.upstream.cancel();
            if(throwable1 != null) {
                CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                this.downstream.onError(compositeException0);
                return;
            }
            this.downstream.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
        this.upstream.cancel();
        this.disposeAfter();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.upstream.request(v);
    }
}

