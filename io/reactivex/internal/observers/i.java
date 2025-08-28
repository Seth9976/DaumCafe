package io.reactivex.internal.observers;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.h;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

public final class i extends CountDownLatch implements b, Future, Q {
    public Object b;
    public Throwable c;
    public final AtomicReference d;

    public i() {
        super(1);
        this.d = new AtomicReference();
    }

    @Override
    public boolean cancel(boolean z) {
        while(true) {
            AtomicReference atomicReference0 = this.d;
            b b0 = (b)atomicReference0.get();
            if(b0 == this) {
                break;
            }
            DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
            if(b0 == disposableHelper0) {
                break;
            }
            do {
                if(atomicReference0.compareAndSet(b0, disposableHelper0)) {
                    if(b0 != null) {
                        b0.dispose();
                    }
                    this.countDown();
                    return true;
                }
            }
            while(atomicReference0.get() == b0);
        }
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
    }

    @Override
    public Object get() {
        if(this.getCount() != 0L) {
            d.verifyNonBlocking();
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
            d.verifyNonBlocking();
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
        return DisposableHelper.isDisposed(((b)this.d.get()));
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.isDone();
    }

    @Override
    public boolean isDone() {
        return this.getCount() == 0L;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        while(true) {
            AtomicReference atomicReference0 = this.d;
            b b0 = (b)atomicReference0.get();
            if(b0 == DisposableHelper.DISPOSED) {
                a.onError(throwable0);
                return;
            }
            this.c = throwable0;
            do {
                if(atomicReference0.compareAndSet(b0, this)) {
                    this.countDown();
                    return;
                }
            }
            while(atomicReference0.get() == b0);
        }
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.d, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        AtomicReference atomicReference0 = this.d;
        b b0 = (b)atomicReference0.get();
        if(b0 == DisposableHelper.DISPOSED) {
            return;
        }
        this.b = object0;
        while(!atomicReference0.compareAndSet(b0, this) && atomicReference0.get() == b0) {
        }
        this.countDown();
    }
}

