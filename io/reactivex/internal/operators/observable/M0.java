package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import v7.H;
import v7.L;

public final class m0 implements b, H {
    public final H b;
    public final long c;
    public final TimeUnit d;
    public final L e;
    public final boolean f;
    public b g;

    public m0(H h0, long v, TimeUnit timeUnit0, L l0, boolean z) {
        super();
        this.b = h0;
        this.c = v;
        this.d = timeUnit0;
        this.e = l0;
        this.f = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.g.dispose();
        this.e.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        j0 j00 = new j0(this);
        this.e.schedule(j00, this.c, this.d);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        k0 k00 = new k0(this, throwable0);
        this.e.schedule(k00, (this.f ? this.c : 0L), this.d);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        l0 l00 = new l0(this, object0);
        this.e.schedule(l00, this.c, this.d);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.g, b0)) {
            this.g = b0;
            this.b.onSubscribe(this);
        }
    }
}

