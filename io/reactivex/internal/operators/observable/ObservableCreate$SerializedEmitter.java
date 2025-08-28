package io.reactivex.internal.operators.observable;

import A7.f;
import F7.a;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.C;

final class ObservableCreate.SerializedEmitter extends AtomicInteger implements C {
    volatile boolean done;
    final C emitter;
    final AtomicThrowable error;
    final b queue;
    private static final long serialVersionUID = 4883307006032401862L;

    public ObservableCreate.SerializedEmitter(C c0) {
        super();
        this.emitter = c0;
        this.error = new AtomicThrowable();
        this.queue = new b(16);
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        C c0 = this.emitter;
        b b0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.error;
        int v = 1;
        while(true) {
            if(c0.isDisposed()) {
                b0.clear();
                return;
            }
            if(atomicThrowable0.get() != null) {
                b0.clear();
                c0.onError(atomicThrowable0.terminate());
                return;
            }
            boolean z = this.done;
            Object object0 = b0.poll();
            if(z && object0 == null) {
                c0.onComplete();
                return;
            }
            if(object0 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            c0.onNext(object0);
        }
    }

    @Override  // v7.C
    public boolean isDisposed() {
        return this.emitter.isDisposed();
    }

    @Override  // v7.C
    public void onComplete() {
        if(!this.emitter.isDisposed() && !this.done) {
            this.done = true;
            this.drain();
        }
    }

    @Override  // v7.C
    public void onError(Throwable throwable0) {
        if(!this.tryOnError(throwable0)) {
            a.onError(throwable0);
        }
    }

    @Override  // v7.C
    public void onNext(Object object0) {
        if(!this.emitter.isDisposed() && !this.done) {
            if(object0 == null) {
                this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if(this.get() != 0 || !this.compareAndSet(0, 1)) {
                b b0 = this.queue;
                __monitor_enter(b0);
                try {
                    b0.offer(object0);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(b0);
                    throw throwable0;
                }
                __monitor_exit(b0);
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

    @Override  // v7.C
    public C serialize() {
        return this;
    }

    @Override  // v7.C
    public void setCancellable(f f0) {
        this.emitter.setCancellable(f0);
    }

    @Override  // v7.C
    public void setDisposable(io.reactivex.disposables.b b0) {
        this.emitter.setDisposable(b0);
    }

    @Override
    public String toString() {
        return this.emitter.toString();
    }

    @Override  // v7.C
    public boolean tryOnError(Throwable throwable0) {
        if(!this.emitter.isDisposed() && !this.done) {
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

