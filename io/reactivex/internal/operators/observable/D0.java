package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.observers.d;
import java.util.concurrent.atomic.AtomicBoolean;

public final class d0 extends d {
    public final e0 c;
    public final long d;
    public final Object e;
    public boolean f;
    public final AtomicBoolean g;

    public d0(e0 e00, long v, Object object0) {
        super();
        this.g = new AtomicBoolean();
        this.c = e00;
        this.d = v;
        this.e = object0;
    }

    public final void a() {
        if(this.g.compareAndSet(false, true)) {
            e0 e00 = this.c;
            Object object0 = this.e;
            if(this.d == e00.f) {
                e00.b.onNext(object0);
            }
        }
    }

    @Override  // io.reactivex.observers.d
    public void onComplete() {
        if(this.f) {
            return;
        }
        this.f = true;
        this.a();
    }

    @Override  // io.reactivex.observers.d
    public void onError(Throwable throwable0) {
        if(this.f) {
            a.onError(throwable0);
            return;
        }
        this.f = true;
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.observers.d
    public void onNext(Object object0) {
        if(this.f) {
            return;
        }
        this.f = true;
        this.dispose();
        this.a();
    }
}

