package io.reactivex.internal.operators.observable;

import A7.g;
import io.reactivex.internal.observers.a;
import v7.H;

public final class z0 extends a {
    public final g g;

    public z0(H h0, g g0) {
        super(h0);
        this.g = g0;
    }

    @Override  // io.reactivex.internal.observers.a
    public void onNext(Object object0) {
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

    @Override  // io.reactivex.internal.observers.a
    public Object poll() {
        Object object0 = this.d.poll();
        if(object0 != null) {
            this.g.accept(object0);
        }
        return object0;
    }

    @Override  // io.reactivex.internal.observers.a
    public int requestFusion(int v) {
        return this.b(v);
    }
}

