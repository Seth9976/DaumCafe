package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.internal.util.h;
import io.reactivex.observers.d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import v7.y;

public final class c extends d implements Iterator {
    public y c;
    public final Semaphore d;
    public final AtomicReference e;

    public c() {
        super();
        this.d = new Semaphore(0);
        this.e = new AtomicReference();
    }

    @Override
    public boolean hasNext() {
        if(this.c != null && this.c.isOnError()) {
            throw h.wrapOrThrow(this.c.getError());
        }
        if(this.c == null) {
            try {
                io.reactivex.internal.util.d.verifyNonBlocking();
                this.d.acquire();
            }
            catch(InterruptedException interruptedException0) {
                this.dispose();
                this.c = y.createOnError(interruptedException0);
                throw h.wrapOrThrow(interruptedException0);
            }
            y y0 = (y)this.e.getAndSet(null);
            this.c = y0;
            if(y0.isOnError()) {
                throw h.wrapOrThrow(y0.getError());
            }
        }
        return this.c.isOnNext();
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.c.getValue();
        this.c = null;
        return object0;
    }

    @Override  // io.reactivex.observers.d
    public void onComplete() {
    }

    @Override  // io.reactivex.observers.d
    public void onError(Throwable throwable0) {
        a.onError(throwable0);
    }

    @Override  // io.reactivex.observers.d
    public void onNext(Object object0) {
        this.onNext(((y)object0));
    }

    public void onNext(y y0) {
        if(this.e.getAndSet(y0) == null) {
            this.d.release();
        }
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Read-only iterator.");
    }
}

