package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import v7.d;
import v7.g;
import v7.o;

final class FlowableFlatMapCompletable.FlatMapCompletableMainSubscriber extends BasicIntQueueSubscription implements o {
    final class InnerConsumer extends AtomicReference implements b, d {
        private static final long serialVersionUID = 0x77710B9F43210614L;

        public InnerConsumer(FlowableFlatMapCompletable.FlatMapCompletableMainSubscriber flowableFlatMapCompletable$FlatMapCompletableMainSubscriber0) {
            FlowableFlatMapCompletable.FlatMapCompletableMainSubscriber.this = flowableFlatMapCompletable$FlatMapCompletableMainSubscriber0;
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
            FlowableFlatMapCompletable.FlatMapCompletableMainSubscriber.this.innerComplete(this);
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            FlowableFlatMapCompletable.FlatMapCompletableMainSubscriber.this.innerError(this, throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    volatile boolean cancelled;
    final boolean delayErrors;
    final c downstream;
    final AtomicThrowable errors;
    final A7.o mapper;
    final int maxConcurrency;
    private static final long serialVersionUID = 0x752C1CE874ED53BFL;
    final a set;
    oe.d upstream;

    public FlowableFlatMapCompletable.FlatMapCompletableMainSubscriber(c c0, A7.o o0, boolean z, int v) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
        this.set = new a();
        this.maxConcurrency = v;
        this.lazySet(1);
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.set.dispose();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
    }

    public void innerComplete(InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0) {
        this.set.delete(flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0);
        this.onComplete();
    }

    public void innerError(InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0, Throwable throwable0) {
        this.set.delete(flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0);
        this.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return true;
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
            this.cancel();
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
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        this.getAndIncrement();
        InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0 = new InnerConsumer(this);
        if(!this.cancelled && this.set.add(flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0)) {
            g0.subscribe(flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0);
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

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        return null;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        return v & 2;
    }
}

