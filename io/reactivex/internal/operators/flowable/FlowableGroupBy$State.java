package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;

final class FlowableGroupBy.State extends BasicIntQueueSubscription implements b {
    final AtomicReference actual;
    final AtomicBoolean cancelled;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final Object key;
    final AtomicBoolean once;
    boolean outputFused;
    final FlowableGroupBy.GroupBySubscriber parent;
    int produced;
    final io.reactivex.internal.queue.b queue;
    final AtomicLong requested;
    private static final long serialVersionUID = -3852313036005250360L;

    public FlowableGroupBy.State(int v, FlowableGroupBy.GroupBySubscriber flowableGroupBy$GroupBySubscriber0, Object object0, boolean z) {
        super();
        this.requested = new AtomicLong();
        this.cancelled = new AtomicBoolean();
        this.actual = new AtomicReference();
        this.once = new AtomicBoolean();
        this.queue = new io.reactivex.internal.queue.b(v);
        this.parent = flowableGroupBy$GroupBySubscriber0;
        this.key = object0;
        this.delayError = z;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        if(this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
            this.drain();
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, boolean z2, long v) {
        if(this.cancelled.get()) {
            while(this.queue.poll() != null) {
                ++v;
            }
            if(v != 0L) {
                this.parent.upstream.request(v);
            }
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    this.queue.clear();
                    c0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    c0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return true;
                }
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        io.reactivex.internal.queue.b b0 = this.queue;
        while(b0.poll() != null) {
            ++this.produced;
        }
        this.tryReplenish();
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
        io.reactivex.internal.queue.b b0 = this.queue;
        c c0 = (c)this.actual.get();
        int v = 1;
        while(true) {
            if(c0 != null) {
                if(this.cancelled.get()) {
                    return;
                }
                boolean z = this.done;
                if(z && !this.delayError) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        b0.clear();
                        c0.onError(throwable0);
                        return;
                    }
                }
                c0.onNext(null);
                if(z) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        c0.onError(throwable1);
                        return;
                    }
                    c0.onComplete();
                    return;
                }
            }
            v = this.addAndGet(-v);
            if(v == 0) {
                return;
            }
            if(c0 == null) {
                c0 = (c)this.actual.get();
            }
        }
    }

    public void drainNormal() {
        io.reactivex.internal.queue.b b0 = this.queue;
        boolean z = this.delayError;
        c c0 = (c)this.actual.get();
        int v = 1;
        while(true) {
            if(c0 != null) {
                long v1 = this.requested.get();
                long v2 = 0L;
                int v3;
                while((v3 = Long.compare(v2, v1)) != 0) {
                    boolean z1 = this.done;
                    Object object0 = b0.poll();
                    if(this.checkTerminated(z1, object0 == null, c0, z, v2)) {
                        return;
                    }
                    if(object0 == null) {
                        break;
                    }
                    c0.onNext(object0);
                    ++v2;
                }
                if(v3 == 0 && this.checkTerminated(this.done, b0.isEmpty(), c0, z, v2)) {
                    return;
                }
                if(v2 != 0L) {
                    if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                        this.requested.addAndGet(-v2);
                    }
                    this.parent.upstream.request(v2);
                }
            }
            v = this.addAndGet(-v);
            if(v == 0) {
                return;
            }
            if(c0 == null) {
                c0 = (c)this.actual.get();
            }
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        if(this.queue.isEmpty()) {
            this.tryReplenish();
            return true;
        }
        return false;
    }

    public void onComplete() {
        this.done = true;
        this.drain();
    }

    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    public void onNext(Object object0) {
        this.queue.offer(object0);
        this.drain();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        Object object0 = this.queue.poll();
        if(object0 != null) {
            ++this.produced;
            return object0;
        }
        this.tryReplenish();
        return null;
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

    @Override  // oe.b
    public void subscribe(c c0) {
        if(this.once.compareAndSet(false, true)) {
            c0.onSubscribe(this);
            this.actual.lazySet(c0);
            this.drain();
            return;
        }
        EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), c0);
    }

    public void tryReplenish() {
        int v = this.produced;
        if(v != 0) {
            this.produced = 0;
            this.parent.upstream.request(((long)v));
        }
    }
}

