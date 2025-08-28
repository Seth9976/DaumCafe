package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.a;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.t;

public final class b implements t {
    public final t b;
    public final AtomicBoolean c;
    public final a d;
    public io.reactivex.disposables.b e;

    public b(t t0, a a0, AtomicBoolean atomicBoolean0) {
        super();
        this.b = t0;
        this.d = a0;
        this.c = atomicBoolean0;
    }

    @Override  // v7.t
    public void onComplete() {
        if(this.c.compareAndSet(false, true)) {
            this.d.delete(this.e);
            this.d.dispose();
            this.b.onComplete();
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        if(this.c.compareAndSet(false, true)) {
            this.d.delete(this.e);
            this.d.dispose();
            this.b.onError(throwable0);
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(io.reactivex.disposables.b b0) {
        this.e = b0;
        this.d.add(b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        if(this.c.compareAndSet(false, true)) {
            this.d.delete(this.e);
            this.d.dispose();
            this.b.onSuccess(object0);
        }
    }
}

