package io.reactivex.internal.observers;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.d;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class h extends CountDownLatch implements b, Future, H {
    public Object b;
    public Throwable c;
    public final AtomicReference d;

    public h() {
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
                throw new TimeoutException(io.reactivex.internal.util.h.timeoutMessage(v, timeUnit0));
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

    @Override  // v7.H
    public void onComplete() {
        if(this.b == null) {
            this.onError(new NoSuchElementException("The source is empty"));
            return;
        }
        while(true) {
            AtomicReference atomicReference0 = this.d;
            b b0 = (b)atomicReference0.get();
            if(b0 == this || b0 == DisposableHelper.DISPOSED) {
                break;
            }
            do {
                if(atomicReference0.compareAndSet(b0, this)) {
                    this.countDown();
                    return;
                }
            }
            while(atomicReference0.get() == b0);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.c == null) {
            this.c = throwable0;
            while(true) {
                AtomicReference atomicReference0 = this.d;
                b b0 = (b)atomicReference0.get();
                if(b0 == this || b0 == DisposableHelper.DISPOSED) {
                    break;
                }
                do {
                    if(atomicReference0.compareAndSet(b0, this)) {
                        this.countDown();
                        return;
                    }
                }
                while(atomicReference0.get() == b0);
            }
            a.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.b != null) {
            ((b)this.d.get()).dispose();
            this.onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.b = object0;
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.d, b0);
    }
}

