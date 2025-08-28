package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import oe.c;
import oe.d;
import v7.o;

final class FlowableElementAt.ElementAtSubscriber extends DeferredScalarSubscription implements o {
    long count;
    final Object defaultValue;
    boolean done;
    final boolean errorOnFewer;
    final long index;
    private static final long serialVersionUID = 0x386F7DD17FCEB6DDL;
    d upstream;

    public FlowableElementAt.ElementAtSubscriber(c c0, long v, Object object0, boolean z) {
        super(c0);
        this.index = v;
        this.defaultValue = object0;
        this.errorOnFewer = z;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            Object object0 = this.defaultValue;
            if(object0 == null) {
                if(this.errorOnFewer) {
                    NoSuchElementException noSuchElementException0 = new NoSuchElementException();
                    this.downstream.onError(noSuchElementException0);
                    return;
                }
                this.downstream.onComplete();
                return;
            }
            this.complete(object0);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        long v = this.count;
        if(v == this.index) {
            this.done = true;
            this.upstream.cancel();
            this.complete(object0);
            return;
        }
        this.count = v + 1L;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

