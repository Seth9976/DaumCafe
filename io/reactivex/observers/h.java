package io.reactivex.observers;

import A7.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.Q;
import v7.d;
import v7.t;

public final class h extends b implements H, Q, d, t {
    public final H j;
    public final AtomicReference k;

    public h() {
        this(TestObserver.EmptyObserver.INSTANCE);
    }

    public h(H h0) {
        super();
        this.k = new AtomicReference();
        this.j = h0;
    }

    @Override  // io.reactivex.observers.b
    public b assertNotSubscribed() {
        return this.assertNotSubscribed();
    }

    public final h assertNotSubscribed() {
        if(this.k.get() != null) {
            throw this.a("Subscribed!");
        }
        if(!this.d.isEmpty()) {
            throw this.a("Not subscribed but errors found");
        }
        return this;
    }

    public final h assertOf(g g0) {
        try {
            g0.accept(this);
            return this;
        }
        catch(Throwable throwable0) {
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
    }

    @Override  // io.reactivex.observers.b
    public b assertSubscribed() {
        return this.assertSubscribed();
    }

    public final h assertSubscribed() {
        if(this.k.get() == null) {
            throw this.a("Not subscribed!");
        }
        return this;
    }

    public final void cancel() {
        this.dispose();
    }

    public static h create() {
        return new h();
    }

    public static h create(H h0) {
        return new h(h0);
    }

    @Override  // io.reactivex.observers.b
    public final void dispose() {
        DisposableHelper.dispose(this.k);
    }

    public final boolean hasSubscription() {
        return this.k.get() != null;
    }

    public final boolean isCancelled() {
        return this.isDisposed();
    }

    @Override  // io.reactivex.observers.b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(((io.reactivex.disposables.b)this.k.get()));
    }

    @Override  // v7.H, v7.t, v7.d
    public void onComplete() {
        CountDownLatch countDownLatch0 = this.b;
        if(!this.g) {
            this.g = true;
            if(this.k.get() == null) {
                IllegalStateException illegalStateException0 = new IllegalStateException("onSubscribe not called in proper order");
                this.d.add(illegalStateException0);
            }
        }
        try {
            this.f = Thread.currentThread();
            ++this.e;
            this.j.onComplete();
        }
        catch(Throwable throwable0) {
            countDownLatch0.countDown();
            throw throwable0;
        }
        countDownLatch0.countDown();
    }

    @Override  // v7.H, v7.t, v7.Q, v7.d
    public void onError(Throwable throwable0) {
        CountDownLatch countDownLatch0 = this.b;
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(!this.g) {
            this.g = true;
            if(this.k.get() == null) {
                volatileSizeArrayList0.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f = Thread.currentThread();
            if(throwable0 == null) {
                volatileSizeArrayList0.add(new NullPointerException("onError received a null Throwable"));
            }
            else {
                volatileSizeArrayList0.add(throwable0);
            }
            this.j.onError(throwable0);
        }
        catch(Throwable throwable1) {
            countDownLatch0.countDown();
            throw throwable1;
        }
        countDownLatch0.countDown();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(!this.g) {
            this.g = true;
            if(this.k.get() == null) {
                volatileSizeArrayList0.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f = Thread.currentThread();
        this.c.add(object0);
        if(object0 == null) {
            volatileSizeArrayList0.add(new NullPointerException("onNext received a null value"));
        }
        this.j.onNext(object0);
    }

    @Override  // v7.H, v7.t, v7.Q, v7.d
    public void onSubscribe(io.reactivex.disposables.b b0) {
        this.f = Thread.currentThread();
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(b0 == null) {
            volatileSizeArrayList0.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        AtomicReference atomicReference0 = this.k;
        do {
            if(atomicReference0.compareAndSet(null, b0)) {
                this.j.onSubscribe(b0);
                return;
            }
        }
        while(atomicReference0.get() == null);
        b0.dispose();
        if(atomicReference0.get() != DisposableHelper.DISPOSED) {
            volatileSizeArrayList0.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + b0));
        }
    }

    @Override  // v7.t, v7.Q
    public void onSuccess(Object object0) {
        this.onNext(object0);
        this.onComplete();
    }
}

