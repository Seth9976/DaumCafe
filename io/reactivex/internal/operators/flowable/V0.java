package io.reactivex.internal.operators.flowable;

import A7.d;
import A7.o;
import io.reactivex.internal.functions.M;
import io.reactivex.internal.subscribers.a;

public final class v0 extends a {
    public final o g;
    public final d h;
    public Object i;
    public boolean j;

    public v0(C7.a a0, o o0, d d0) {
        super(a0);
        this.g = o0;
        this.h = d0;
    }

    @Override  // io.reactivex.internal.subscribers.a
    public void onNext(Object object0) {
        if(!this.tryOnNext(object0)) {
            this.c.request(1L);
        }
    }

    @Override  // io.reactivex.internal.subscribers.a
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

    @Override  // io.reactivex.internal.subscribers.a
    public int requestFusion(int v) {
        return this.b(v);
    }

    @Override  // io.reactivex.internal.subscribers.a
    public boolean tryOnNext(Object object0) {
        if(this.e) {
            return false;
        }
        C7.a a0 = this.b;
        if(this.f != 0) {
            return a0.tryOnNext(object0);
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
        a0.onNext(object0);
        return true;
    }
}

