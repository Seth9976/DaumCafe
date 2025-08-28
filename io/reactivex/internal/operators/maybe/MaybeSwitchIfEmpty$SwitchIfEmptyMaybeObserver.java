package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

final class MaybeSwitchIfEmpty.SwitchIfEmptyMaybeObserver extends AtomicReference implements b, t {
    final t downstream;
    final w other;
    private static final long serialVersionUID = 0xE124AF7B0D3A04F8L;

    public MaybeSwitchIfEmpty.SwitchIfEmptyMaybeObserver(t t0, w w0) {
        super();
        this.downstream = t0;
        this.other = w0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        b b0 = (b)this.get();
        if(b0 != DisposableHelper.DISPOSED && this.compareAndSet(b0, null)) {
            L0 l00 = new L0(this, this.downstream);
            ((q)this.other).subscribe(l00);
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }
}

