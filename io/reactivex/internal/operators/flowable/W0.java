package io.reactivex.internal.operators.flowable;

import A7.d;
import A7.o;
import C7.a;
import io.reactivex.internal.functions.M;
import io.reactivex.internal.subscribers.b;
import oe.c;

public final class w0 extends b implements a {
    public final o g;
    public final d h;
    public Object i;
    public boolean j;

    public w0(c c0, o o0, d d0) {
        super(c0);
        this.g = o0;
        this.h = d0;
    }

    @Override  // io.reactivex.internal.subscribers.b, C7.a
    public void onNext(Object object0) {
        if(!this.tryOnNext(object0)) {
            this.c.request(1L);
        }
    }

    @Override  // io.reactivex.internal.subscribers.b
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
            if(this.f != 1) {
                this.c.request(1L);
            }
        }
    }

    @Override  // io.reactivex.internal.subscribers.b
    public int requestFusion(int v) {
        return this.b(v);
    }

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        if(this.e) {
            return false;
        }
        c c0 = this.b;
        if(this.f != 0) {
            c0.onNext(object0);
            return true;
        }
        try {
            Object object1 = this.g.apply(object0);
            if(this.j) {
                boolean z = ((M)this.h).test(this.i, object1);
                this.i = object1;
                if(z) {
                    return false;
                }
            }
            else {
                this.j = true;
                this.i = object1;
            }
        }
        catch(Throwable throwable0) {
            this.a(throwable0);
            return true;
        }
        c0.onNext(object0);
        return true;
    }
}

