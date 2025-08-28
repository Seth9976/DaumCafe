package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oe.b;
import v7.j;
import v7.y;

public final class h implements Iterator {
    public final i b;
    public final b c;
    public Object d;
    public boolean e;
    public boolean f;
    public Throwable g;
    public boolean h;

    public h(b b0, i i0) {
        super();
        this.e = true;
        this.f = true;
        this.c = b0;
        this.b = i0;
    }

    @Override
    public boolean hasNext() {
        i i0;
        Throwable throwable0 = this.g;
        if(throwable0 != null) {
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
        if(!this.e) {
            return false;
        }
        if(this.f) {
            try {
                i0 = this.b;
                if(!this.h) {
                    this.h = true;
                    i0.d.set(1);
                    j.fromPublisher(this.c).materialize().subscribe(i0);
                }
                y y0 = i0.takeNext();
                if(y0.isOnNext()) {
                    this.f = false;
                    this.d = y0.getValue();
                    return true;
                }
                this.e = false;
                if(!y0.isOnComplete()) {
                    if(!y0.isOnError()) {
                        throw new IllegalStateException("Should not reach here");
                    }
                    Throwable throwable1 = y0.getError();
                    this.g = throwable1;
                    throw io.reactivex.internal.util.h.wrapOrThrow(throwable1);
                }
                return false;
            }
            catch(InterruptedException interruptedException0) {
            }
            i0.dispose();
            this.g = interruptedException0;
            throw io.reactivex.internal.util.h.wrapOrThrow(interruptedException0);
        }
        return true;
    }

    @Override
    public Object next() {
        Throwable throwable0 = this.g;
        if(throwable0 != null) {
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        this.f = true;
        return this.d;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Read only iterator");
    }
}

