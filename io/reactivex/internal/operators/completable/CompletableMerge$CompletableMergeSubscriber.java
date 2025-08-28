package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;
import v7.o;

final class CompletableMerge.CompletableMergeSubscriber extends AtomicInteger implements b, o {
    final class MergeInnerObserver extends AtomicReference implements b, d {
        private static final long serialVersionUID = 0x37CE7CBCA0ACE5DL;

        public MergeInnerObserver(CompletableMerge.CompletableMergeSubscriber completableMerge$CompletableMergeSubscriber0) {
            CompletableMerge.CompletableMergeSubscriber.this = completableMerge$CompletableMergeSubscriber0;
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
            CompletableMerge.CompletableMergeSubscriber.this.innerComplete(this);
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            CompletableMerge.CompletableMergeSubscriber.this.innerError(this, throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final boolean delayErrors;
    final d downstream;
    final AtomicThrowable error;
    final int maxConcurrency;
    private static final long serialVersionUID = -2108443387387077490L;
    final a set;
    oe.d upstream;

    public CompletableMerge.CompletableMergeSubscriber(d d0, int v, boolean z) {
        super();
        this.downstream = d0;
        this.maxConcurrency = v;
        this.delayErrors = z;
        this.set = new a();
        this.error = new AtomicThrowable();
        this.lazySet(1);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.cancel();
        this.set.dispose();
    }

    public void innerComplete(MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0) {
        this.set.delete(completableMerge$CompletableMergeSubscriber$MergeInnerObserver0);
        if(this.decrementAndGet() == 0) {
            Throwable throwable0 = (Throwable)this.error.get();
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

    public void innerError(MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0, Throwable throwable0) {
        this.set.delete(completableMerge$CompletableMergeSubscriber$MergeInnerObserver0);
        if(!this.delayErrors) {
            this.upstream.cancel();
            this.set.dispose();
            if(!this.error.addThrowable(throwable0)) {
                F7.a.onError(throwable0);
            }
            else if(this.getAndSet(0) > 0) {
                Throwable throwable1 = this.error.terminate();
                this.downstream.onError(throwable1);
            }
        }
        else if(this.error.addThrowable(throwable0)) {
            if(this.decrementAndGet() == 0) {
                Throwable throwable2 = this.error.terminate();
                this.downstream.onError(throwable2);
                return;
            }
            if(this.maxConcurrency != 0x7FFFFFFF) {
                this.upstream.request(1L);
            }
        }
        else {
            F7.a.onError(throwable0);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.set.isDisposed();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.decrementAndGet() == 0) {
            if(((Throwable)this.error.get()) != null) {
                Throwable throwable0 = this.error.terminate();
                this.downstream.onError(throwable0);
                return;
            }
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(!this.delayErrors) {
            this.set.dispose();
            if(!this.error.addThrowable(throwable0)) {
                F7.a.onError(throwable0);
            }
            else if(this.getAndSet(0) > 0) {
                Throwable throwable1 = this.error.terminate();
                this.downstream.onError(throwable1);
            }
        }
        else if(!this.error.addThrowable(throwable0)) {
            F7.a.onError(throwable0);
        }
        else if(this.decrementAndGet() == 0) {
            Throwable throwable2 = this.error.terminate();
            this.downstream.onError(throwable2);
        }
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.onNext(((g)object0));
    }

    public void onNext(g g0) {
        this.getAndIncrement();
        MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0 = new MergeInnerObserver(this);
        this.set.add(completableMerge$CompletableMergeSubscriber$MergeInnerObserver0);
        g0.subscribe(completableMerge$CompletableMergeSubscriber$MergeInnerObserver0);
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

