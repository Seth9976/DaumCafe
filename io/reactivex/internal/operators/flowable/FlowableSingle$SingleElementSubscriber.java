package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import oe.c;
import oe.d;
import v7.o;

final class FlowableSingle.SingleElementSubscriber extends DeferredScalarSubscription implements o {
    final Object defaultValue;
    boolean done;
    final boolean failOnEmpty;
    private static final long serialVersionUID = 0xB34F876BA0FE37DFL;
    d upstream;

    public FlowableSingle.SingleElementSubscriber(c c0, Object object0, boolean z) {
        super(c0);
        this.defaultValue = object0;
        this.failOnEmpty = z;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        Object object0 = this.value;
        this.value = null;
        if(object0 == null) {
            object0 = this.defaultValue;
        }
        if(object0 == null) {
            if(this.failOnEmpty) {
                NoSuchElementException noSuchElementException0 = new NoSuchElementException();
                this.downstream.onError(noSuchElementException0);
                return;
            }
            this.downstream.onComplete();
            return;
        }
        this.complete(object0);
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
        if(this.value != null) {
            this.done = true;
            this.upstream.cancel();
            IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException("Sequence contains more than one element!");
            this.downstream.onError(illegalArgumentException0);
            return;
        }
        this.value = object0;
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

