package io.reactivex.internal.operators.flowable;

import A7.g;
import io.reactivex.internal.subscribers.b;
import oe.c;

public final class z0 extends b {
    public final g g;

    public z0(c c0, g g0) {
        super(c0);
        this.g = g0;
    }

    @Override  // io.reactivex.internal.subscribers.b
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        this.b.onNext(object0);
        if(this.f == 0) {
            try {
                this.g.accept(object0);
            }
            catch(Throwable throwable0) {
                this.a(throwable0);
            }
        }
    }

    @Override  // io.reactivex.internal.subscribers.b
    public Object poll() {
        Object object0 = this.d.poll();
        if(object0 != null) {
            this.g.accept(object0);
        }
        return object0;
    }

    @Override  // io.reactivex.internal.subscribers.b
    public int requestFusion(int v) {
        return this.b(v);
    }
}

