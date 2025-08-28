package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.d;
import v7.g;

final class ObservableFlatMapCompletable.FlatMapCompletableMainObserver extends BasicIntQueueDisposable implements H {
    final class InnerObserver extends AtomicReference implements b, d {
        private static final long serialVersionUID = 0x77710B9F43210614L;

        public InnerObserver(ObservableFlatMapCompletable.FlatMapCompletableMainObserver observableFlatMapCompletable$FlatMapCompletableMainObserver0) {
            ObservableFlatMapCompletable.FlatMapCompletableMainObserver.this = observableFlatMapCompletable$FlatMapCompletableMainObserver0;
            super();
        }

        @Override  // io.reactivex.disposables.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((b)this.get()));
        }

        @Override  // v7.d
        public void onComplete() {
            ObservableFlatMapCompletable.FlatMapCompletableMainObserver.this.innerComplete(this);
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            ObservableFlatMapCompletable.FlatMapCompletableMainObserver.this.innerError(this, throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final boolean delayErrors;
    volatile boolean disposed;
    final H downstream;
    final AtomicThrowable errors;
    final o mapper;
    private static final long serialVersionUID = 0x752C1CE874ED53BFL;
    final a set;
    b upstream;

    public ObservableFlatMapCompletable.FlatMapCompletableMainObserver(H h0, o o0, boolean z) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
        this.set = new a();
        this.lazySet(1);
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void clear() {
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        this.disposed = true;
        this.upstream.dispose();
        this.set.dispose();
    }

    public void innerComplete(InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0) {
        this.set.delete(observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0);
        this.onComplete();
    }

    public void innerError(InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0, Throwable throwable0) {
        this.set.delete(observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0);
        this.onError(throwable0);
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isEmpty() {
        return true;
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.decrementAndGet() == 0) {
            Throwable throwable0 = this.errors.terminate();
            if(throwable0 != null) {
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(!this.errors.addThrowable(throwable0)) {
            F7.a.onError(throwable0);
        }
        else if(!this.delayErrors) {
            this.dispose();
            if(this.getAndSet(0) > 0) {
                Throwable throwable2 = this.errors.terminate();
                this.downstream.onError(throwable2);
            }
        }
        else if(this.decrementAndGet() == 0) {
            Throwable throwable1 = this.errors.terminate();
            this.downstream.onError(throwable1);
        }
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        g g0;
        try {
            g0 = (g)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.dispose();
            this.onError(throwable0);
            return;
        }
        this.getAndIncrement();
        InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0 = new InnerObserver(this);
        if(!this.disposed && this.set.add(observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0)) {
            g0.subscribe(observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public Object poll() {
        return null;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public int requestFusion(int v) {
        return v & 2;
    }
}

