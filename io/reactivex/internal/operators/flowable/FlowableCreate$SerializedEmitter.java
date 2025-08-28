package io.reactivex.internal.operators.flowable;

import A7.f;
import C7.n;
import F7.a;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.l;

final class FlowableCreate.SerializedEmitter extends AtomicInteger implements l {
    volatile boolean done;
    final FlowableCreate.BaseEmitter emitter;
    final AtomicThrowable error;
    final n queue;
    private static final long serialVersionUID = 4883307006032401862L;

    public FlowableCreate.SerializedEmitter(FlowableCreate.BaseEmitter flowableCreate$BaseEmitter0) {
        super();
        this.emitter = flowableCreate$BaseEmitter0;
        this.error = new AtomicThrowable();
        this.queue = new b(16);
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        FlowableCreate.BaseEmitter flowableCreate$BaseEmitter0 = this.emitter;
        n n0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.error;
        int v = 1;
        while(true) {
            if(flowableCreate$BaseEmitter0.isCancelled()) {
                n0.clear();
                return;
            }
            if(atomicThrowable0.get() != null) {
                n0.clear();
                flowableCreate$BaseEmitter0.onError(atomicThrowable0.terminate());
                return;
            }
            boolean z = this.done;
            Object object0 = n0.poll();
            if(z && object0 == null) {
                flowableCreate$BaseEmitter0.onComplete();
                return;
            }
            if(object0 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            flowableCreate$BaseEmitter0.onNext(object0);
        }
    }

    @Override  // v7.l
    public boolean isCancelled() {
        return this.emitter.isCancelled();
    }

    @Override  // v7.l
    public void onComplete() {
        if(!this.emitter.isCancelled() && !this.done) {
            this.done = true;
            this.drain();
        }
    }

    @Override  // v7.l
    public void onError(Throwable throwable0) {
        if(!this.tryOnError(throwable0)) {
            a.onError(throwable0);
        }
    }

    @Override  // v7.l
    public void onNext(Object object0) {
        if(!this.emitter.isCancelled() && !this.done) {
            if(object0 == null) {
                this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if(this.get() != 0 || !this.compareAndSet(0, 1)) {
                n n0 = this.queue;
                __monitor_enter(n0);
                try {
                    n0.offer(object0);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(n0);
                    throw throwable0;
                }
                __monitor_exit(n0);
                if(this.getAndIncrement() != 0) {
                    return;
                }
            }
            else {
                this.emitter.onNext(object0);
                if(this.decrementAndGet() == 0) {
                    return;
                }
            }
            this.drainLoop();
        }
    }

    @Override  // v7.l
    public long requested() {
        return this.emitter.requested();
    }

    @Override  // v7.l
    public l serialize() {
        return this;
    }

    @Override  // v7.l
    public void setCancellable(f f0) {
        this.emitter.setCancellable(f0);
    }

    @Override  // v7.l
    public void setDisposable(io.reactivex.disposables.b b0) {
        this.emitter.setDisposable(b0);
    }

    @Override
    public String toString() {
        return this.emitter.toString();
    }

    @Override  // v7.l
    public boolean tryOnError(Throwable throwable0) {
        if(!this.emitter.isCancelled() && !this.done) {
            if(throwable0 == null) {
                throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if(this.error.addThrowable(throwable0)) {
                this.done = true;
                this.drain();
                return true;
            }
        }
        return false;
    }
}

