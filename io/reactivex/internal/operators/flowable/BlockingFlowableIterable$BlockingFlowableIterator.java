package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import v7.o;

final class BlockingFlowableIterable.BlockingFlowableIterator extends AtomicReference implements b, Runnable, Iterator, o {
    final long batchSize;
    final Condition condition;
    volatile boolean done;
    volatile Throwable error;
    final long limit;
    final Lock lock;
    long produced;
    final SpscArrayQueue queue;
    private static final long serialVersionUID = 0x5CEA3901B29DCB72L;

    public BlockingFlowableIterable.BlockingFlowableIterator(int v) {
        super();
        this.queue = new SpscArrayQueue(v);
        this.batchSize = (long)v;
        this.limit = (long)(v - (v >> 2));
        ReentrantLock reentrantLock0 = new ReentrantLock();
        this.lock = reentrantLock0;
        this.condition = reentrantLock0.newCondition();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
        this.signalConsumer();
    }

    @Override
    public boolean hasNext() {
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
            d.verifyNonBlocking();
            this.lock.lock();
            while(true) {
                try {
                    try {
                        if(this.done || !this.queue.isEmpty() || this.isDisposed()) {
                            break;
                        }
                        this.condition.await();
                    }
                    catch(InterruptedException interruptedException0) {
                        this.run();
                        throw h.wrapOrThrow(interruptedException0);
                    }
                }
                catch(Throwable throwable2) {
                    this.lock.unlock();
                    throw throwable2;
                }
            }
            this.lock.unlock();
        }
        return true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.queue.poll();
        long v = this.produced + 1L;
        if(v == this.limit) {
            this.produced = 0L;
            ((oe.d)this.get()).request(v);
            return object0;
        }
        this.produced = v;
        return object0;
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.signalConsumer();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.done = true;
        this.signalConsumer();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.queue.offer(object0)) {
            SubscriptionHelper.cancel(this);
            this.onError(new MissingBackpressureException("Queue full?!"));
            return;
        }
        this.signalConsumer();
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
        SubscriptionHelper.setOnce(this, d0, this.batchSize);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    @Override
    public void run() {
        SubscriptionHelper.cancel(this);
        this.signalConsumer();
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

