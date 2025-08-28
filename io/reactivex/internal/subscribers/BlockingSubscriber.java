package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

public final class BlockingSubscriber extends AtomicReference implements d, o {
    public static final Object TERMINATED = null;
    final Queue queue;
    private static final long serialVersionUID = 0xBC551743F607B3E4L;

    static {
        BlockingSubscriber.TERMINATED = new Object();
    }

    public BlockingSubscriber(Queue queue0) {
        super();
        this.queue = queue0;
    }

    @Override  // oe.d
    public void cancel() {
        if(SubscriptionHelper.cancel(this)) {
            this.queue.offer(BlockingSubscriber.TERMINATED);
        }
    }

    public boolean isCancelled() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        Object object0 = NotificationLite.error(throwable0);
        this.queue.offer(object0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.queue.offer(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            Object object0 = NotificationLite.subscription(this);
            this.queue.offer(object0);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        ((d)this.get()).request(v);
    }
}

