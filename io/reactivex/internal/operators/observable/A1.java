package io.reactivex.internal.operators.observable;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.b;
import java.util.Iterator;
import v7.H;

public final class a1 extends b {
    public final H b;
    public final Iterator c;
    public volatile boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    public a1(H h0, Iterator iterator0) {
        super();
        this.b = h0;
        this.c = iterator0;
    }

    @Override  // io.reactivex.internal.observers.b
    public void clear() {
        this.f = true;
    }

    @Override  // io.reactivex.internal.observers.b
    public void dispose() {
        this.d = true;
    }

    @Override  // io.reactivex.internal.observers.b
    public boolean isDisposed() {
        return this.d;
    }

    @Override  // io.reactivex.internal.observers.b
    public boolean isEmpty() {
        return this.f;
    }

    @Override  // io.reactivex.internal.observers.b
    public Object poll() {
        if(this.f) {
            return null;
        }
        Iterator iterator0 = this.c;
        if(!this.g) {
            this.g = true;
        }
        else if(!iterator0.hasNext()) {
            this.f = true;
            return null;
        }
        Object object0 = iterator0.next();
        return N.requireNonNull(object0, "The iterator returned a null value");
    }

    @Override  // io.reactivex.internal.observers.b
    public int requestFusion(int v) {
        if((v & 1) != 0) {
            this.e = true;
            return 1;
        }
        return 0;
    }
}

