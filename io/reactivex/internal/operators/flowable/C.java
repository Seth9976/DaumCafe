package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.h;
import io.reactivex.subscribers.b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import v7.y;

public final class c extends b implements Iterator {
    public final Semaphore c;
    public final AtomicReference d;
    public y e;

    public c() {
        super();
        this.c = new Semaphore(0);
        this.d = new AtomicReference();
    }

    @Override
    public boolean hasNext() {
        if(this.e != null && this.e.isOnError()) {
            throw h.wrapOrThrow(this.e.getError());
        }
        if((this.e == null || this.e.isOnNext()) && this.e == null) {
            try {
                d.verifyNonBlocking();
                this.c.acquire();
            }
            catch(InterruptedException interruptedException0) {
                this.dispose();
                this.e = y.createOnError(interruptedException0);
                throw h.wrapOrThrow(interruptedException0);
            }
            y y0 = (y)this.d.getAndSet(null);
            this.e = y0;
            if(y0.isOnError()) {
                throw h.wrapOrThrow(y0.getError());
            }
        }
        return this.e.isOnNext();
    }

    @Override
    public Object next() {
        if(!this.hasNext() || !this.e.isOnNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.e.getValue();
        this.e = null;
        return object0;
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        a.onError(throwable0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((y)object0));
    }

    public void onNext(y y0) {
        if(this.d.getAndSet(y0) == null) {
            this.c.release();
        }
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Read-only iterator.");
    }
}

