package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.d;

public final class a implements d {
    public final AtomicBoolean b;
    public final io.reactivex.disposables.a c;
    public final d d;
    public b e;

    public a(io.reactivex.disposables.a a0, AtomicBoolean atomicBoolean0, d d0) {
        super();
        this.b = atomicBoolean0;
        this.c = a0;
        this.d = d0;
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.b.compareAndSet(false, true)) {
            this.c.delete(this.e);
            this.c.dispose();
            this.d.onComplete();
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        if(this.b.compareAndSet(false, true)) {
            this.c.delete(this.e);
            this.c.dispose();
            this.d.onError(throwable0);
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        this.e = b0;
        this.c.add(b0);
    }
}

