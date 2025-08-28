package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableDelaySubscriptionOther.MainSubscriber extends AtomicLong implements d, o {
    final class OtherSubscriber extends AtomicReference implements o {
        private static final long serialVersionUID = 0xC9FA006D126F7036L;

        public OtherSubscriber(FlowableDelaySubscriptionOther.MainSubscriber flowableDelaySubscriptionOther$MainSubscriber0) {
            FlowableDelaySubscriptionOther.MainSubscriber.this = flowableDelaySubscriptionOther$MainSubscriber0;
            super();
        }

        @Override  // v7.o
        public void onComplete() {
            if(((d)this.get()) != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther.MainSubscriber.this.next();
            }
        }

        @Override  // v7.o
        public void onError(Throwable throwable0) {
            if(((d)this.get()) != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther.MainSubscriber.this.downstream.onError(throwable0);
                return;
            }
            a.onError(throwable0);
        }

        @Override  // v7.o
        public void onNext(Object object0) {
            d d0 = (d)this.get();
            SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
            if(d0 != subscriptionHelper0) {
                this.lazySet(subscriptionHelper0);
                d0.cancel();
                FlowableDelaySubscriptionOther.MainSubscriber.this.next();
            }
        }

        @Override  // v7.o
        public void onSubscribe(d d0) {
            if(SubscriptionHelper.setOnce(this, d0)) {
                d0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }

    final c downstream;
    final b main;
    final OtherSubscriber other;
    private static final long serialVersionUID = 0x1F5C76316D984587L;
    final AtomicReference upstream;

    public FlowableDelaySubscriptionOther.MainSubscriber(c c0, b b0) {
        super();
        this.downstream = c0;
        this.main = b0;
        this.other = new OtherSubscriber(this);
        this.upstream = new AtomicReference();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        SubscriptionHelper.cancel(this.upstream);
    }

    public void next() {
        this.main.subscribe(this);
    }

    @Override  // v7.o
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this, d0);
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            SubscriptionHelper.deferredRequest(this.upstream, this, v);
        }
    }
}

