package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

abstract class FlowableObserveOn.BaseObserveOnSubscriber extends BasicIntQueueSubscription implements Runnable, o {
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final int limit;
    boolean outputFused;
    final int prefetch;
    long produced;
    C7.o queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x8DA213F8E9ADFFB7L;
    int sourceMode;
    d upstream;
    final L worker;

    public FlowableObserveOn.BaseObserveOnSubscriber(L l0, boolean z, int v) {
        super();
        this.worker = l0;
        this.delayError = z;
        this.prefetch = v;
        this.requested = new AtomicLong();
        this.limit = v - (v >> 2);
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public final void cancel() {
        if(this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        this.worker.dispose();
        if(!this.outputFused && this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public final boolean checkTerminated(boolean z, boolean z1, c c0) {
        if(this.cancelled) {
            this.clear();
            return true;
        }
        if(z) {
            if(!this.delayError) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    this.cancelled = true;
                    this.clear();
                    c0.onError(throwable1);
                    this.worker.dispose();
                    return true;
                }
                if(z1) {
                    this.cancelled = true;
                    c0.onComplete();
                    this.worker.dispose();
                    return true;
                }
            }
            else if(z1) {
                this.cancelled = true;
                Throwable throwable0 = this.error;
                if(throwable0 == null) {
                    c0.onComplete();
                }
                else {
                    c0.onError(throwable0);
                }
                this.worker.dispose();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public final void clear() {
        this.queue.clear();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public final boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override  // v7.o
    public final void onComplete() {
        if(!this.done) {
            this.done = true;
            this.trySchedule();
        }
    }

    @Override  // v7.o
    public final void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        this.trySchedule();
    }

    @Override  // v7.o
    public final void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(this.sourceMode == 2) {
            this.trySchedule();
            return;
        }
        if(!this.queue.offer(object0)) {
            this.upstream.cancel();
            this.error = new MissingBackpressureException("Queue is full?!");
            this.done = true;
        }
        this.trySchedule();
    }

    @Override  // v7.o
    public abstract void onSubscribe(d arg1);

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public abstract Object poll();

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public final void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.trySchedule();
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public final int requestFusion(int v) {
        if((v & 2) != 0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }

    @Override
    public final void run() {
        if(this.outputFused) {
            this.runBackfused();
            return;
        }
        if(this.sourceMode == 1) {
            this.runSync();
            return;
        }
        this.runAsync();
    }

    public abstract void runAsync();

    public abstract void runBackfused();

    public abstract void runSync();

    public final void trySchedule() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        this.worker.schedule(this);
    }
}

