package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import v7.H;

final class BlockingObservableIterable.BlockingObservableIterator extends AtomicReference implements b, Iterator, H {
    final Condition condition;
    volatile boolean done;
    volatile Throwable error;
    final Lock lock;
    final io.reactivex.internal.queue.b queue;
    private static final long serialVersionUID = 0x5CEA3901B29DCB72L;

    public BlockingObservableIterable.BlockingObservableIterator(int v) {
        super();
        this.queue = new io.reactivex.internal.queue.b(v);
        ReentrantLock reentrantLock0 = new ReentrantLock();
        this.lock = reentrantLock0;
        this.condition = reentrantLock0.newCondition();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.signalConsumer();
    }

    @Override
    public boolean hasNext() {
    alab1:
        while(true) {
            if(this.isDisposed()) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    throw h.wrapOrThrow(throwable0);
                }
                return false;
            }
            boolean z = this.done;
            boolean z1 = this.queue.isEmpty();
            if(z) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    throw h.wrapOrThrow(throwable1);
                }
                if(z1) {
                    return false;
                }
            }
            if(!z1) {
                break;
            }
            try {
                d.verifyNonBlocking();
                this.lock.lock();
            }
            catch(InterruptedException interruptedException0) {
                DisposableHelper.dispose(this);
                this.signalConsumer();
                throw h.wrapOrThrow(interruptedException0);
            }
            while(true) {
                try {
                    if(this.done || !this.queue.isEmpty() || this.isDisposed()) {
                        goto label_23;
                    }
                    this.condition.await();
                }
                catch(Throwable throwable2) {
                    try {
                        this.lock.unlock();
                        throw throwable2;
                    label_23:
                        this.lock.unlock();
                        continue alab1;
                    }
                    catch(InterruptedException interruptedException0) {
                    }
                    break;
                }
            }
            DisposableHelper.dispose(this);
            this.signalConsumer();
            throw h.wrapOrThrow(interruptedException0);
        }
        return true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.queue.poll();
    }

    @Override  // v7.H
    public void onComplete() {
        this.done = true;
        this.signalConsumer();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.done = true;
        this.signalConsumer();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.queue.offer(object0);
        this.signalConsumer();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    public void signalConsumer() {
        this.lock.lock();
        try {
            this.condition.signalAll();
        }
        catch(Throwable throwable0) {
            this.lock.unlock();
            throw throwable0;
        }
        this.lock.unlock();
    }
}

