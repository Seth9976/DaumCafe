package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import v7.t;

final class MaybeMergeArray.MergeMaybeObserver extends BasicIntQueueSubscription implements t {
    volatile boolean cancelled;
    long consumed;
    final c downstream;
    final AtomicThrowable error;
    boolean outputFused;
    final x0 queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xF6D5CDFB62FBA745L;
    final a set;
    final int sourceCount;

    public MaybeMergeArray.MergeMaybeObserver(c c0, int v, x0 x00) {
        super();
        this.downstream = c0;
        this.sourceCount = v;
        this.set = new a();
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
        this.queue = x00;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.set.dispose();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.queue.clear();
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        if(this.outputFused) {
            this.drainFused();
            return;
        }
        this.drainNormal();
    }

    public void drainFused() {
        c c0 = this.downstream;
        x0 x00 = this.queue;
        int v = 1;
        do {
            if(this.cancelled) {
                x00.clear();
                return;
            }
            Throwable throwable0 = (Throwable)this.error.get();
            if(throwable0 != null) {
                x00.clear();
                c0.onError(throwable0);
                return;
            }
            boolean z = x00.producerIndex() == this.sourceCount;
            if(!x00.isEmpty()) {
                c0.onNext(null);
            }
            if(z) {
                c0.onComplete();
                return;
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public void drainNormal() {
        c c0 = this.downstream;
        x0 x00 = this.queue;
        long v = this.consumed;
        int v1 = 1;
        do {
            long v2 = this.requested.get();
            int v3;
            while((v3 = Long.compare(v, v2)) != 0) {
                if(this.cancelled) {
                    x00.clear();
                    return;
                }
                if(((Throwable)this.error.get()) != null) {
                    x00.clear();
                    c0.onError(this.error.terminate());
                    return;
                }
                if(x00.consumerIndex() == this.sourceCount) {
                    c0.onComplete();
                    return;
                }
                Object object0 = x00.poll();
                if(object0 == null) {
                    break;
                }
                if(object0 != NotificationLite.COMPLETE) {
                    c0.onNext(object0);
                    ++v;
                }
            }
            if(v3 == 0) {
                if(((Throwable)this.error.get()) != null) {
                    x00.clear();
                    c0.onError(this.error.terminate());
                    return;
                }
                while(x00.peek() == NotificationLite.COMPLETE) {
                    x00.drop();
                }
                if(x00.consumerIndex() == this.sourceCount) {
                    c0.onComplete();
                    return;
                }
            }
            this.consumed = v;
            v1 = this.addAndGet(-v1);
        }
        while(v1 != 0);
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override  // v7.t
    public void onComplete() {
        this.queue.offer(NotificationLite.COMPLETE);
        this.drain();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            this.set.dispose();
            this.queue.offer(NotificationLite.COMPLETE);
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        this.set.add(b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.queue.offer(object0);
        this.drain();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        Object object0;
        do {
            object0 = this.queue.poll();
        }
        while(object0 == NotificationLite.COMPLETE);
        return object0;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        if((v & 2) != 0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }
}

