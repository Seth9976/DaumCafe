package io.reactivex.internal.operators.single;

import A7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

final class SingleDoOnDispose.DoOnDisposeObserver extends AtomicReference implements b, Q {
    final Q downstream;
    private static final long serialVersionUID = 0x88E0578D829B6E18L;
    b upstream;

    public SingleDoOnDispose.DoOnDisposeObserver(Q q0, a a0) {
        super();
        this.downstream = q0;
        this.lazySet(a0);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        a a0 = (a)this.getAndSet(null);
        if(a0 != null) {
            try {
                a0.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
            this.upstream.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }
}

