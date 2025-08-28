package io.reactivex.internal.operators.parallel;

import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.d;
import v7.L;
import v7.o;

abstract class ParallelRunOn.BaseRunOnSubscriber extends AtomicInteger implements Runnable, d, o {
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    Throwable error;
    final int limit;
    final int prefetch;
    final SpscArrayQueue queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x7FFC3440018B78E6L;
    d upstream;
    final L worker;

    public ParallelRunOn.BaseRunOnSubscriber(int v, SpscArrayQueue spscArrayQueue0, L l0) {
        super();
        this.requested = new AtomicLong();
        this.prefetch = v;
        this.queue = spscArrayQueue0;
        this.limit = v - (v >> 2);
        this.worker = l0;
    }

    @Override  // oe.d
    public final void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    @Override  // v7.o
    public final void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.schedule();
    }

    @Override  // v7.o
    public final void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        this.schedule();
    }

    @Override  // v7.o
    public final void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(!this.queue.offer(object0)) {
            this.upstream.cancel();
            this.onError(new MissingBackpressureException("Queue is full?!"));
            return;
        }
        this.schedule();
    }

    @Override  // v7.o
    public abstract void onSubscribe(d arg1);

    @Override  // oe.d
    public final void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            c.add(this.requested, v);
            this.schedule();
        }
    }

    public final void schedule() {
        if(this.getAndIncrement() == 0) {
            this.worker.schedule(this);
        }
    }
}

