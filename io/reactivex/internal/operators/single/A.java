package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.Q;

public final class a implements Q {
    public final io.reactivex.disposables.a b;
    public final Q c;
    public final AtomicBoolean d;
    public b e;

    public a(Q q0, io.reactivex.disposables.a a0, AtomicBoolean atomicBoolean0) {
        super();
        this.c = q0;
        this.b = a0;
        this.d = atomicBoolean0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        if(this.d.compareAndSet(false, true)) {
            this.b.delete(this.e);
            this.b.dispose();
            this.c.onError(throwable0);
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.e = b0;
        this.b.add(b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        if(this.d.compareAndSet(false, true)) {
            this.b.delete(this.e);
            this.b.dispose();
            this.c.onSuccess(object0);
        }
    }
}

