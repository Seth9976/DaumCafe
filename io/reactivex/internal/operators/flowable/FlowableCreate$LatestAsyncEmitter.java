package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;

final class FlowableCreate.LatestAsyncEmitter extends FlowableCreate.BaseEmitter {
    volatile boolean done;
    Throwable error;
    final AtomicReference queue;
    private static final long serialVersionUID = 0x37D61F4A35BDDA6FL;
    final AtomicInteger wip;

    public FlowableCreate.LatestAsyncEmitter(c c0) {
        super(c0);
        this.queue = new AtomicReference();
        this.wip = new AtomicInteger();
    }

    public void drain() {
        boolean z;
        if(this.wip.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        AtomicReference atomicReference0 = this.queue;
        int v = 1;
        do {
            long v1 = this.get();
            long v2;
            for(v2 = 0L; true; ++v2) {
                int v3 = Long.compare(v2, v1);
                z = false;
                if(v3 == 0) {
                    break;
                }
                if(this.isCancelled()) {
                    atomicReference0.lazySet(null);
                    return;
                }
                boolean z1 = this.done;
                Object object0 = atomicReference0.getAndSet(null);
                if(z1 && object0 == null) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        this.error(throwable0);
                        return;
                    }
                    this.complete();
                    return;
                }
                if(object0 == null) {
                    break;
                }
                c0.onNext(object0);
            }
            if(v3 == 0) {
                if(this.isCancelled()) {
                    atomicReference0.lazySet(null);
                    return;
                }
                boolean z2 = this.done;
                if(atomicReference0.get() == null) {
                    z = true;
                }
                if(z2 && z) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        this.error(throwable1);
                        return;
                    }
                    this.complete();
                    return;
                }
            }
            if(v2 != 0L) {
                io.reactivex.internal.util.c.produced(this, v2);
            }
            v = this.wip.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onNext(Object object0) {
        if(!this.done && !this.isCancelled()) {
            if(object0 == null) {
                this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            this.queue.set(object0);
            this.drain();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onRequested() {
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onUnsubscribed() {
        if(this.wip.getAndIncrement() == 0) {
            this.queue.lazySet(null);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public boolean tryOnError(Throwable throwable0) {
        if(!this.done && !this.isCancelled()) {
            if(throwable0 == null) {
                this.onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.error = throwable0;
            this.done = true;
            this.drain();
            return true;
        }
        return false;
    }
}

