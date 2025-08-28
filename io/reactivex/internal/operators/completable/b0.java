package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.d;

public final class b0 implements d {
    public final a b;
    public final AtomicBoolean c;
    public final d d;

    public b0(a a0, AtomicBoolean atomicBoolean0, d d0) {
        super();
        this.b = a0;
        this.c = atomicBoolean0;
        this.d = d0;
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.c.compareAndSet(false, true)) {
            this.b.dispose();
            this.d.onComplete();
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        if(this.c.compareAndSet(false, true)) {
            this.b.dispose();
            this.d.onError(throwable0);
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        this.b.add(b0);
    }
}

