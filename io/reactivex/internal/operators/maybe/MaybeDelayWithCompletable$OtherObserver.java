package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.q;
import v7.t;
import v7.w;

final class MaybeDelayWithCompletable.OtherObserver extends AtomicReference implements b, d {
    final t downstream;
    private static final long serialVersionUID = 0x9C3039C7940AB61L;
    final w source;

    public MaybeDelayWithCompletable.OtherObserver(t t0, w w0) {
        super();
        this.downstream = t0;
        this.source = w0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.d
    public void onComplete() {
        s s0 = new s(this, this.downstream);
        ((q)this.source).subscribe(s0);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }
}

