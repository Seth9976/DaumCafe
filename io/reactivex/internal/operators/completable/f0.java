package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.b;
import v7.H;
import v7.d;

public final class f0 extends b implements d {
    public final H b;
    public io.reactivex.disposables.b c;

    public f0(H h0) {
        super();
        this.b = h0;
    }

    @Override  // io.reactivex.internal.observers.b
    public void clear() {
    }

    @Override  // io.reactivex.internal.observers.b
    public void dispose() {
        this.c.dispose();
    }

    @Override  // io.reactivex.internal.observers.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // io.reactivex.internal.observers.b
    public boolean isEmpty() {
        return true;
    }

    @Override  // v7.d
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(io.reactivex.disposables.b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // io.reactivex.internal.observers.b
    public Object poll() {
        return null;
    }

    public Void poll() [...] // Inlined contents

    @Override  // io.reactivex.internal.observers.b
    public int requestFusion(int v) {
        return v & 2;
    }
}

