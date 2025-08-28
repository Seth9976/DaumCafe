package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableTimeout.TimeoutFallbackObserver extends AtomicReference implements b, E3, H {
    final H downstream;
    F fallback;
    final AtomicLong index;
    final o itemTimeoutIndicator;
    private static final long serialVersionUID = 0x97CCD7903B241CEBL;
    final SequentialDisposable task;
    final AtomicReference upstream;

    public ObservableTimeout.TimeoutFallbackObserver(H h0, o o0, F f0) {
        super();
        this.downstream = h0;
        this.itemTimeoutIndicator = o0;
        this.task = new SequentialDisposable();
        this.fallback = f0;
        this.index = new AtomicLong();
        this.upstream = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
        this.task.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onComplete();
            this.task.dispose();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onError(throwable0);
            this.task.dispose();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        F f0;
        long v = this.index.get();
        if(v != 0x7FFFFFFFFFFFFFFFL && this.index.compareAndSet(v, v + 1L)) {
            b b0 = (b)this.task.get();
            if(b0 != null) {
                b0.dispose();
            }
            this.downstream.onNext(object0);
            try {
                f0 = (F)N.requireNonNull(this.itemTimeoutIndicator.apply(object0), "The itemTimeoutIndicator returned a null ObservableSource.");
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                ((b)this.upstream.get()).dispose();
                this.index.getAndSet(0x7FFFFFFFFFFFFFFFL);
                this.downstream.onError(throwable0);
                return;
            }
            ObservableTimeout.TimeoutConsumer observableTimeout$TimeoutConsumer0 = new ObservableTimeout.TimeoutConsumer(v + 1L, this);
            if(this.task.replace(observableTimeout$TimeoutConsumer0)) {
                f0.subscribe(observableTimeout$TimeoutConsumer0);
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.upstream, b0);
    }

    @Override  // io.reactivex.internal.operators.observable.E3
    public void onTimeout(long v) {
        if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            DisposableHelper.dispose(this.upstream);
            F f0 = this.fallback;
            this.fallback = null;
            f0.subscribe(new G3(this.downstream, this));
        }
    }

    @Override  // io.reactivex.internal.operators.observable.E3
    public void onTimeoutError(long v, Throwable throwable0) {
        if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            DisposableHelper.dispose(this);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    public void startFirstTimeout(F f0) {
        if(f0 != null) {
            ObservableTimeout.TimeoutConsumer observableTimeout$TimeoutConsumer0 = new ObservableTimeout.TimeoutConsumer(0L, this);
            if(this.task.replace(observableTimeout$TimeoutConsumer0)) {
                f0.subscribe(observableTimeout$TimeoutConsumer0);
            }
        }
    }
}

