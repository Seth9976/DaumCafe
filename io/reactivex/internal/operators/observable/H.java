package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import v7.F;
import v7.y;

public final class h implements Iterator {
    public final i b;
    public final F c;
    public Object d;
    public boolean e;
    public boolean f;
    public Throwable g;
    public boolean h;

    public h(F f0, i i0) {
        super();
        this.e = true;
        this.f = true;
        this.c = f0;
        this.b = i0;
    }

    @Override
    public boolean hasNext() {
        y y0;
        Throwable throwable0 = this.g;
        if(throwable0 != null) {
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
        if(!this.e) {
            return false;
        }
        if(this.f) {
            i i0 = this.b;
            if(!this.h) {
                this.h = true;
                i0.d.set(1);
                new V1(this.c).subscribe(i0);
            }
            try {
                y0 = i0.takeNext();
            }
            catch(InterruptedException interruptedException0) {
                i0.dispose();
                this.g = interruptedException0;
                throw io.reactivex.internal.util.h.wrapOrThrow(interruptedException0);
            }
            if(y0.isOnNext()) {
                this.f = false;
                this.d = y0.getValue();
                return true;
            }
            this.e = false;
            if(!y0.isOnComplete()) {
                Throwable throwable1 = y0.getError();
                this.g = throwable1;
                throw io.reactivex.internal.util.h.wrapOrThrow(throwable1);
            }
            return false;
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

