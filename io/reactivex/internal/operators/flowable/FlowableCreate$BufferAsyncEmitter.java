package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.b;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;

final class FlowableCreate.BufferAsyncEmitter extends FlowableCreate.BaseEmitter {
    volatile boolean done;
    Throwable error;
    final b queue;
    private static final long serialVersionUID = 0x21AEF8F9F7F1CBC3L;
    final AtomicInteger wip;

    public FlowableCreate.BufferAsyncEmitter(c c0, int v) {
        super(c0);
        this.queue = new b(v);
        this.wip = new AtomicInteger();
    }

    public void drain() {
        if(this.wip.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        b b0 = this.queue;
        int v = 1;
        do {
            long v1 = this.get();
            long v2 = 0L;
            int v3;
            while((v3 = Long.compare(v2, v1)) != 0) {
                if(this.isCancelled()) {
                    b0.clear();
                    return;
                }
                boolean z = this.done;
                Object object0 = b0.poll();
                if(z && object0 == null) {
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
                ++v2;
            }
            if(v3 == 0) {
                if(this.isCancelled()) {
                    b0.clear();
                    return;
                }
                if(this.done && b0.isEmpty()) {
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
            this.queue.offer(object0);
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
            this.queue.clear();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public boolean tryOnError(Throwable throwable0) {
        if(!this.done && !this.isCancelled()) {
            if(throwable0 == null) {
                throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.error = throwable0;
            this.done = true;
            this.drain();
            return true;
        }
        return false;
    }
}

