package io.reactivex.internal.operators.flowable;

import A7.g;
import io.reactivex.internal.subscribers.a;

public final class y0 extends a {
    public final g g;

    public y0(C7.a a0, g g0) {
        super(a0);
        this.g = g0;
    }

    @Override  // io.reactivex.internal.subscribers.a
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

    @Override  // io.reactivex.internal.subscribers.a
    public Object poll() {
        Object object0 = this.d.poll();
        if(object0 != null) {
            this.g.accept(object0);
        }
        return object0;
    }

    @Override  // io.reactivex.internal.subscribers.a
    public int requestFusion(int v) {
        return this.b(v);
    }

    @Override  // io.reactivex.internal.subscribers.a
    public boolean tryOnNext(Object object0) {
        boolean z = this.b.tryOnNext(object0);
        try {
            this.g.accept(object0);
        }
        catch(Throwable throwable0) {
            this.a(throwable0);
        }
        return z;
    }
}

