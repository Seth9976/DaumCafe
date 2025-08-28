package io.reactivex.internal.operators.observable;

import A7.d;
import A7.o;
import io.reactivex.internal.functions.M;
import io.reactivex.internal.observers.a;
import v7.H;

public final class x0 extends a {
    public final o g;
    public final d h;
    public Object i;
    public boolean j;

    public x0(H h0, o o0, d d0) {
        super(h0);
        this.g = o0;
        this.h = d0;
    }

    @Override  // io.reactivex.internal.observers.a
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        H h0 = this.b;
        if(this.f != 0) {
            h0.onNext(object0);
            return;
        }
        try {
            Object object1 = this.g.apply(object0);
            if(this.j) {
                boolean z = ((M)this.h).test(this.i, object1);
                this.i = object1;
                if(z) {
                    return;
                }
            }
            else {
                this.j = true;
                this.i = object1;
            }
        }
        catch(Throwable throwable0) {
            this.a(throwable0);
            return;
        }
        h0.onNext(object0);
    }

    @Override  // io.reactivex.internal.observers.a
    public Object poll() {
        while(true) {
            Object object0 = this.d.poll();
            if(object0 == null) {
                return null;
            }
            Object object1 = this.g.apply(object0);
            if(!this.j) {
                this.j = true;
                this.i = object1;
                return object0;
            }
            if(!((M)this.h).test(this.i, object1)) {
                this.i = object1;
                return object0;
            }
            this.i = object1;
        }
    }

    @Override  // io.reactivex.internal.observers.a
    public int requestFusion(int v) {
        return this.b(v);
    }
}

