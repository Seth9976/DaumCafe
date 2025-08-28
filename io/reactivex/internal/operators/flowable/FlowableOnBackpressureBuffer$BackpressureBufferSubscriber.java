package io.reactivex.internal.operators.flowable;

import A7.a;
import C7.n;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableOnBackpressureBuffer.BackpressureBufferSubscriber extends BasicIntQueueSubscription implements o {
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final c downstream;
    Throwable error;
    final a onOverflow;
    boolean outputFused;
    final n queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xDD1A90E4E0555E3EL;
    d upstream;

    public FlowableOnBackpressureBuffer.BackpressureBufferSubscriber(c c0, int v, boolean z, boolean z1, a a0) {
        super();
        this.requested = new AtomicLong();
        this.downstream = c0;
        this.onOverflow = a0;
        this.delayError = z1;
        b b0 = z ? new b(v) : new SpscArrayQueue(v);
        this.queue = b0;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if(!this.outputFused && this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0) {
        if(this.cancelled) {
            this.queue.clear();
            return true;
        }
        if(z) {
            if(!this.delayError) {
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
        this.queue.clear();
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            n n0 = this.queue;
            c c0 = this.downstream;
            int v = 1;
            while(true) {
                if(this.checkTerminated(this.done, n0.isEmpty(), c0)) {
                    return;
                }
                long v1 = this.requested.get();
                long v2 = 0L;
                int v3;
                while((v3 = Long.compare(v2, v1)) != 0) {
                    boolean z = this.done;
                    Object object0 = n0.poll();
                    if(this.checkTerminated(z, object0 == null, c0)) {
                        return;
                    }
                    if(object0 == null) {
                        break;
                    }
                    c0.onNext(object0);
                    ++v2;
                }
                if(v3 == 0 && this.checkTerminated(this.done, n0.isEmpty(), c0)) {
                    return;
                }
                if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.addAndGet(-v2);
                }
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        if(this.outputFused) {
            this.downstream.onComplete();
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.done = true;
        if(this.outputFused) {
            this.downstream.onError(throwable0);
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.queue.offer(object0)) {
            this.upstream.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Buffer is full");
            try {
                this.onOverflow.run();
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                missingBackpressureException0.initCause(throwable0);
            }
            this.onError(missingBackpressureException0);
            return;
        }
        if(this.outputFused) {
            this.downstream.onNext(null);
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        return this.queue.poll();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        if(!this.outputFused && SubscriptionHelper.validate(v)) {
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

