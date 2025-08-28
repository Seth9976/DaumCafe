package io.reactivex.internal.operators.observable;

import C7.n;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.A;
import v7.H;
import v7.t;

final class ObservableMergeWithMaybe.MergeWithObserver extends AtomicInteger implements b, H {
    static final class OtherObserver extends AtomicReference implements t {
        final ObservableMergeWithMaybe.MergeWithObserver parent;
        private static final long serialVersionUID = -2935427570954647017L;

        public OtherObserver(ObservableMergeWithMaybe.MergeWithObserver observableMergeWithMaybe$MergeWithObserver0) {
            super();
            this.parent = observableMergeWithMaybe$MergeWithObserver0;
        }

        @Override  // v7.t
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override  // v7.t
        public void onError(Throwable throwable0) {
            this.parent.otherError(throwable0);
        }

        @Override  // v7.t
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.t
        public void onSuccess(Object object0) {
            this.parent.otherSuccess(object0);
        }
    }

    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    volatile boolean disposed;
    final H downstream;
    final AtomicThrowable error;
    final AtomicReference mainDisposable;
    volatile boolean mainDone;
    final OtherObserver otherObserver;
    volatile int otherState;
    volatile n queue;
    private static final long serialVersionUID = 0xC042756724718909L;
    Object singleItem;

    public ObservableMergeWithMaybe.MergeWithObserver(H h0) {
        super();
        this.downstream = h0;
        this.mainDisposable = new AtomicReference();
        this.otherObserver = new OtherObserver(this);
        this.error = new AtomicThrowable();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.disposed = true;
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
        if(this.getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
        }
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        H h0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.disposed) {
                this.singleItem = null;
                this.queue = null;
                return;
            }
            if(this.error.get() != null) {
                this.singleItem = null;
                this.queue = null;
                h0.onError(this.error.terminate());
                return;
            }
            int v1 = this.otherState;
            if(v1 == 1) {
                Object object0 = this.singleItem;
                this.singleItem = null;
                this.otherState = 2;
                h0.onNext(object0);
                v1 = 2;
            }
            boolean z = this.mainDone;
            Object object1 = this.queue == null ? null : this.queue.poll();
            if(z && object1 == null && v1 == 2) {
                this.queue = null;
                h0.onComplete();
                return;
            }
            if(object1 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            h0.onNext(object1);
        }
    }

    public n getOrCreateQueue() {
        n n0 = this.queue;
        if(n0 == null) {
            n0 = new io.reactivex.internal.queue.b(A.bufferSize());
            this.queue = n0;
        }
        return n0;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.mainDisposable.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        this.mainDone = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            DisposableHelper.dispose(this.otherObserver);
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.compareAndSet(0, 1)) {
            this.downstream.onNext(object0);
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        else {
            this.getOrCreateQueue().offer(object0);
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        this.drainLoop();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.mainDisposable, b0);
    }

    public void otherComplete() {
        this.otherState = 2;
        this.drain();
    }

    public void otherError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            DisposableHelper.dispose(this.mainDisposable);
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    public void otherSuccess(Object object0) {
        if(this.compareAndSet(0, 1)) {
            this.downstream.onNext(object0);
            this.otherState = 2;
        }
        else {
            this.singleItem = object0;
            this.otherState = 1;
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        this.drainLoop();
    }
}

