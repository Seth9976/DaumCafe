package io.reactivex.internal.operators.flowable;

import C7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableSkipUntil.SkipUntilMainSubscriber extends AtomicInteger implements a, d {
    final class OtherSubscriber extends AtomicReference implements o {
        private static final long serialVersionUID = 0xB265128CE6E6C03FL;

        public OtherSubscriber(FlowableSkipUntil.SkipUntilMainSubscriber flowableSkipUntil$SkipUntilMainSubscriber0) {
            FlowableSkipUntil.SkipUntilMainSubscriber.this = flowableSkipUntil$SkipUntilMainSubscriber0;
            super();
        }

        @Override  // v7.o
        public void onComplete() {
            FlowableSkipUntil.SkipUntilMainSubscriber.this.gate = true;
        }

        @Override  // v7.o
        public void onError(Throwable throwable0) {
            SubscriptionHelper.cancel(FlowableSkipUntil.SkipUntilMainSubscriber.this.upstream);
            i.onError(FlowableSkipUntil.SkipUntilMainSubscriber.this.downstream, throwable0, FlowableSkipUntil.SkipUntilMainSubscriber.this, FlowableSkipUntil.SkipUntilMainSubscriber.this.error);
        }

        @Override  // v7.o
        public void onNext(Object object0) {
            FlowableSkipUntil.SkipUntilMainSubscriber.this.gate = true;
            ((d)this.get()).cancel();
        }

        @Override  // v7.o
        public void onSubscribe(d d0) {
            SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
        }
    }

    final c downstream;
    final AtomicThrowable error;
    volatile boolean gate;
    final OtherSubscriber other;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xA8F8FDC35C3068E3L;
    final AtomicReference upstream;

    public FlowableSkipUntil.SkipUntilMainSubscriber(c c0) {
        super();
        this.downstream = c0;
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
        this.other = new OtherSubscriber(this);
        this.error = new AtomicThrowable();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override  // C7.a
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        i.onComplete(this.downstream, this, this.error);
    }

    @Override  // C7.a
    public void onError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.other);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // C7.a
    public void onNext(Object object0) {
        if(!this.tryOnNext(object0)) {
            ((d)this.upstream.get()).request(1L);
        }
    }

    @Override  // C7.a
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
    }

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        if(this.gate) {
            i.onNext(this.downstream, object0, this, this.error);
            return true;
        }
        return false;
    }
}

