package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableTakeUntil.TakeUntilMainSubscriber extends AtomicInteger implements d, o {
    final class OtherSubscriber extends AtomicReference implements o {
        private static final long serialVersionUID = 0xCE23BBA5D9F0D0CEL;

        public OtherSubscriber(FlowableTakeUntil.TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber0) {
            FlowableTakeUntil.TakeUntilMainSubscriber.this = flowableTakeUntil$TakeUntilMainSubscriber0;
            super();
        }

        @Override  // v7.o
        public void onComplete() {
            SubscriptionHelper.cancel(FlowableTakeUntil.TakeUntilMainSubscriber.this.upstream);
            i.onComplete(FlowableTakeUntil.TakeUntilMainSubscriber.this.downstream, FlowableTakeUntil.TakeUntilMainSubscriber.this, FlowableTakeUntil.TakeUntilMainSubscriber.this.error);
        }

        @Override  // v7.o
        public void onError(Throwable throwable0) {
            SubscriptionHelper.cancel(FlowableTakeUntil.TakeUntilMainSubscriber.this.upstream);
            i.onError(FlowableTakeUntil.TakeUntilMainSubscriber.this.downstream, throwable0, FlowableTakeUntil.TakeUntilMainSubscriber.this, FlowableTakeUntil.TakeUntilMainSubscriber.this.error);
        }

        @Override  // v7.o
        public void onNext(Object object0) {
            SubscriptionHelper.cancel(this);
            this.onComplete();
        }

        @Override  // v7.o
        public void onSubscribe(d d0) {
            SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
        }
    }

    final c downstream;
    final AtomicThrowable error;
    final OtherSubscriber other;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xBB5E1FCF35ECA6B9L;
    final AtomicReference upstream;

    public FlowableTakeUntil.TakeUntilMainSubscriber(c c0) {
        super();
        this.downstream = c0;
        this.requested = new AtomicLong();
        this.upstream = new AtomicReference();
        this.other = new OtherSubscriber(this);
        this.error = new AtomicThrowable();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override  // v7.o
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        i.onComplete(this.downstream, this, this.error);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.other);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        i.onNext(this.downstream, object0, this, this.error);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
    }
}

