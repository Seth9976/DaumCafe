package io.reactivex.subscribers;

import A7.g;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.internal.util.h;
import io.reactivex.observers.b;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

public final class e extends b implements d, o {
    public final c j;
    public volatile boolean k;
    public final AtomicReference l;
    public final AtomicLong m;

    public e() {
        this(TestSubscriber.EmptySubscriber.INSTANCE, 0x7FFFFFFFFFFFFFFFL);
    }

    public e(long v) {
        this(TestSubscriber.EmptySubscriber.INSTANCE, v);
    }

    public e(c c0) {
        this(c0, 0x7FFFFFFFFFFFFFFFL);
    }

    public e(c c0, long v) {
        super();
        if(v < 0L) {
            throw new IllegalArgumentException("Negative initial request not allowed");
        }
        this.j = c0;
        this.l = new AtomicReference();
        this.m = new AtomicLong(v);
    }

    @Override  // io.reactivex.observers.b
    public b assertNotSubscribed() {
        return this.assertNotSubscribed();
    }

    public final e assertNotSubscribed() {
        if(this.l.get() != null) {
            throw this.a("Subscribed!");
        }
        if(!this.d.isEmpty()) {
            throw this.a("Not subscribed but errors found");
        }
        return this;
    }

    public final e assertOf(g g0) {
        try {
            g0.accept(this);
            return this;
        }
        catch(Throwable throwable0) {
            throw h.wrapOrThrow(throwable0);
        }
    }

    @Override  // io.reactivex.observers.b
    public b assertSubscribed() {
        return this.assertSubscribed();
    }

    public final e assertSubscribed() {
        if(this.l.get() == null) {
            throw this.a("Not subscribed!");
        }
        return this;
    }

    @Override  // oe.d
    public final void cancel() {
        if(!this.k) {
            this.k = true;
            SubscriptionHelper.cancel(this.l);
        }
    }

    public static e create() {
        return new e();
    }

    public static e create(long v) {
        return new e(v);
    }

    public static e create(c c0) {
        return new e(c0);
    }

    @Override  // io.reactivex.observers.b
    public final void dispose() {
        this.cancel();
    }

    public final boolean hasSubscription() {
        return this.l.get() != null;
    }

    public final boolean isCancelled() {
        return this.k;
    }

    @Override  // io.reactivex.observers.b
    public final boolean isDisposed() {
        return this.k;
    }

    @Override  // v7.o
    public void onComplete() {
        CountDownLatch countDownLatch0 = this.b;
        if(!this.g) {
            this.g = true;
            if(this.l.get() == null) {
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

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        CountDownLatch countDownLatch0 = this.b;
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(!this.g) {
            this.g = true;
            if(this.l.get() == null) {
                volatileSizeArrayList0.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f = Thread.currentThread();
            volatileSizeArrayList0.add(throwable0);
            if(throwable0 == null) {
                volatileSizeArrayList0.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.j.onError(throwable0);
        }
        catch(Throwable throwable1) {
            countDownLatch0.countDown();
            throw throwable1;
        }
        countDownLatch0.countDown();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(!this.g) {
            this.g = true;
            if(this.l.get() == null) {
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

    @Override  // v7.o
    public void onSubscribe(d d0) {
        this.f = Thread.currentThread();
        VolatileSizeArrayList volatileSizeArrayList0 = this.d;
        if(d0 == null) {
            volatileSizeArrayList0.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        AtomicReference atomicReference0 = this.l;
        do {
            if(atomicReference0.compareAndSet(null, d0)) {
                this.j.onSubscribe(d0);
                long v = this.m.getAndSet(0L);
                if(v != 0L) {
                    d0.request(v);
                }
                return;
            }
        }
        while(atomicReference0.get() == null);
        d0.cancel();
        if(atomicReference0.get() != SubscriptionHelper.CANCELLED) {
            volatileSizeArrayList0.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + d0));
        }
    }

    @Override  // oe.d
    public final void request(long v) {
        SubscriptionHelper.deferredRequest(this.l, this.m, v);
    }

    public final e requestMore(long v) {
        this.request(v);
        return this;
    }
}

