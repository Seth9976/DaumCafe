package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableGroupBy.State extends AtomicInteger implements b, F {
    final AtomicReference actual;
    final AtomicBoolean cancelled;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final Object key;
    final AtomicBoolean once;
    final ObservableGroupBy.GroupByObserver parent;
    final io.reactivex.internal.queue.b queue;
    private static final long serialVersionUID = -3852313036005250360L;

    public ObservableGroupBy.State(int v, ObservableGroupBy.GroupByObserver observableGroupBy$GroupByObserver0, Object object0, boolean z) {
        super();
        this.cancelled = new AtomicBoolean();
        this.once = new AtomicBoolean();
        this.actual = new AtomicReference();
        this.queue = new io.reactivex.internal.queue.b(v);
        this.parent = observableGroupBy$GroupByObserver0;
        this.key = object0;
        this.delayError = z;
    }

    public boolean checkTerminated(boolean z, boolean z1, H h0, boolean z2) {
        if(this.cancelled.get()) {
            this.queue.clear();
            this.parent.cancel(this.key);
            this.actual.lazySet(null);
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    this.queue.clear();
                    this.actual.lazySet(null);
                    h0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    this.actual.lazySet(null);
                    h0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                Throwable throwable0 = this.error;
                this.actual.lazySet(null);
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return true;
                }
                h0.onComplete();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.cancelled.compareAndSet(false, true) && this.getAndIncrement() == 0) {
            this.actual.lazySet(null);
            this.parent.cancel(this.key);
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        io.reactivex.internal.queue.b b0 = this.queue;
        boolean z = this.delayError;
        H h0 = (H)this.actual.get();
        int v = 1;
        while(true) {
            if(h0 != null) {
                while(true) {
                    boolean z1 = this.done;
                    Object object0 = b0.poll();
                    if(this.checkTerminated(z1, object0 == null, h0, z)) {
                        return;
                    }
                    if(object0 == null) {
                        break;
                    }
                    h0.onNext(object0);
                }
            }
            v = this.addAndGet(-v);
            if(v == 0) {
                return;
            }
            if(h0 == null) {
                h0 = (H)this.actual.get();
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled.get();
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

    @Override  // v7.F
    public void subscribe(H h0) {
        if(this.once.compareAndSet(false, true)) {
            h0.onSubscribe(this);
            this.actual.lazySet(h0);
            if(this.cancelled.get()) {
                this.actual.lazySet(null);
                return;
            }
            this.drain();
            return;
        }
        EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), h0);
    }
}

