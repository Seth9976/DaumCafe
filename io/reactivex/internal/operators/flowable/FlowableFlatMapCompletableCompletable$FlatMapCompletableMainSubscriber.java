package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;
import v7.o;

final class FlowableFlatMapCompletableCompletable.FlatMapCompletableMainSubscriber extends AtomicInteger implements b, o {
    final class InnerObserver extends AtomicReference implements b, d {
        private static final long serialVersionUID = 0x77710B9F43210614L;

        public InnerObserver(FlowableFlatMapCompletableCompletable.FlatMapCompletableMainSubscriber flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber0) {
            FlowableFlatMapCompletableCompletable.FlatMapCompletableMainSubscriber.this = flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber0;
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
            FlowableFlatMapCompletableCompletable.FlatMapCompletableMainSubscriber.this.innerComplete(this);
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            FlowableFlatMapCompletableCompletable.FlatMapCompletableMainSubscriber.this.innerError(this, throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final boolean delayErrors;
    volatile boolean disposed;
    final d downstream;
    final AtomicThrowable errors;
    final A7.o mapper;
    final int maxConcurrency;
    private static final long serialVersionUID = 0x752C1CE874ED53BFL;
    final a set;
    oe.d upstream;

    public FlowableFlatMapCompletableCompletable.FlatMapCompletableMainSubscriber(d d0, A7.o o0, boolean z, int v) {
        super();
        this.downstream = d0;
        this.mapper = o0;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
        this.set = new a();
        this.maxConcurrency = v;
        this.lazySet(1);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.disposed = true;
        this.upstream.cancel();
        this.set.dispose();
    }

    public void innerComplete(InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0) {
        this.set.delete(flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0);
        this.onComplete();
    }

    public void innerError(InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0, Throwable throwable0) {
        this.set.delete(flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0);
        this.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.set.isDisposed();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.decrementAndGet() == 0) {
            Throwable throwable0 = this.errors.terminate();
            if(throwable0 != null) {
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onComplete();
            return;
        }
        if(this.maxConcurrency != 0x7FFFFFFF) {
            this.upstream.request(1L);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(!this.errors.addThrowable(throwable0)) {
            F7.a.onError(throwable0);
        }
        else if(this.delayErrors) {
            if(this.decrementAndGet() == 0) {
                Throwable throwable1 = this.errors.terminate();
                this.downstream.onError(throwable1);
                return;
            }
            if(this.maxConcurrency != 0x7FFFFFFF) {
                this.upstream.request(1L);
            }
        }
        else {
            this.dispose();
            if(this.getAndSet(0) > 0) {
                Throwable throwable2 = this.errors.terminate();
                this.downstream.onError(throwable2);
            }
        }
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        g g0;
        try {
            g0 = (g)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        this.getAndIncrement();
        InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0 = new InnerObserver(this);
        if(!this.disposed && this.set.add(flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0)) {
            g0.subscribe(flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            int v = this.maxConcurrency;
            if(v == 0x7FFFFFFF) {
                d0.request(0x7FFFFFFFFFFFFFFFL);
                return;
            }
            d0.request(((long)v));
        }
    }
}

