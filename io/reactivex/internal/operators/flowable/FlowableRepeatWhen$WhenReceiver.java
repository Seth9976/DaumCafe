package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.d;
import v7.o;

final class FlowableRepeatWhen.WhenReceiver extends AtomicInteger implements d, o {
    final AtomicLong requested;
    private static final long serialVersionUID = 2827772011130406689L;
    final b source;
    FlowableRepeatWhen.WhenSourceSubscriber subscriber;
    final AtomicReference upstream;

    public FlowableRepeatWhen.WhenReceiver(b b0) {
        super();
        this.source = b0;
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
    }

    @Override  // v7.o
    public void onComplete() {
        this.subscriber.cancel();
        this.subscriber.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.subscriber.cancel();
        this.subscriber.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.getAndIncrement() == 0) {
            while(true) {
                if(this.upstream.get() == SubscriptionHelper.CANCELLED) {
                    return;
                }
                this.source.subscribe(this.subscriber);
                if(this.decrementAndGet() == 0) {
                    break;
                }
            }
        }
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

