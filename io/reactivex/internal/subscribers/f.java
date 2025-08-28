package io.reactivex.internal.subscribers;

import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.h;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

public final class f extends CountDownLatch implements Future, d, o {
    public Object b;
    public Throwable c;
    public final AtomicReference d;

    public f() {
        super(1);
        this.d = new AtomicReference();
    }

    @Override  // oe.d
    public void cancel() {
    }

    @Override
    public boolean cancel(boolean z) {
        while(true) {
            AtomicReference atomicReference0 = this.d;
            d d0 = (d)atomicReference0.get();
            if(d0 == this) {
                break;
            }
            SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
            if(d0 == subscriptionHelper0) {
                break;
            }
            do {
                if(atomicReference0.compareAndSet(d0, subscriptionHelper0)) {
                    if(d0 != null) {
                        d0.cancel();
                    }
                    this.countDown();
                    return true;
                }
            }
            while(atomicReference0.get() == d0);
        }
        return false;
    }

    @Override
    public Object get() {
        if(this.getCount() != 0L) {
            io.reactivex.internal.util.d.verifyNonBlocking();
            this.await();
        }
        if(this.isCancelled()) {
            throw new CancellationException();
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw new ExecutionException(throwable0);
        }
        return this.b;
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        if(this.getCount() != 0L) {
            io.reactivex.internal.util.d.verifyNonBlocking();
            if(!this.await(v, timeUnit0)) {
                throw new TimeoutException(h.timeoutMessage(v, timeUnit0));
            }
        }
        if(this.isCancelled()) {
            throw new CancellationException();
        }
        Throwable throwable0 = this.c;
        if(throwable0 != null) {
            throw new ExecutionException(throwable0);
        }
        return this.b;
    }

    @Override
    public boolean isCancelled() {
        return this.d.get() == SubscriptionHelper.CANCELLED;
    }

    @Override
    public boolean isDone() {
        return this.getCount() == 0L;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.b == null) {
            this.onError(new NoSuchElementException("The source is empty"));
            return;
        }
        while(true) {
            AtomicReference atomicReference0 = this.d;
            d d0 = (d)atomicReference0.get();
            if(d0 == this || d0 == SubscriptionHelper.CANCELLED) {
                break;
            }
            do {
                if(atomicReference0.compareAndSet(d0, this)) {
                    this.countDown();
                    return;
                }
            }
            while(atomicReference0.get() == d0);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        while(true) {
            AtomicReference atomicReference0 = this.d;
            d d0 = (d)atomicReference0.get();
            if(d0 == this || d0 == SubscriptionHelper.CANCELLED) {
                break;
            }
            this.c = throwable0;
            do {
                if(atomicReference0.compareAndSet(d0, this)) {
                    this.countDown();
                    return;
                }
            }
            while(atomicReference0.get() == d0);
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.b != null) {
            ((d)this.d.get()).cancel();
            this.onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.b = object0;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this.d, d0, 0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // oe.d
    public void request(long v) {
    }
}

