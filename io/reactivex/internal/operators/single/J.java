package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import v7.Q;

public final class j implements Q {
    public final SequentialDisposable b;
    public final Q c;
    public final k d;

    public j(k k0, SequentialDisposable sequentialDisposable0, Q q0) {
        super();
        this.d = k0;
        this.b = sequentialDisposable0;
        this.c = q0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        h h0 = new h(this, throwable0);
        b b0 = this.d.e.scheduleDirect(h0, (this.d.f ? this.d.c : 0L), this.d.d);
        this.b.replace(b0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.b.replace(b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        i i0 = new i(this, object0);
        b b0 = this.d.e.scheduleDirect(i0, this.d.c, this.d.d);
        this.b.replace(b0);
    }
}

