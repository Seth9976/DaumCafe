package io.reactivex.internal.operators.maybe;

import A7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import v7.t;

final class MaybeDoFinally.DoFinallyObserver extends AtomicInteger implements b, t {
    final t downstream;
    final a onFinally;
    private static final long serialVersionUID = 0x3907BA0B13897E3DL;
    b upstream;

    public MaybeDoFinally.DoFinallyObserver(t t0, a a0) {
        super();
        this.downstream = t0;
        this.onFinally = a0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
        this.runFinally();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.t
    public void onComplete() {
        this.downstream.onComplete();
        this.runFinally();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
        this.runFinally();
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
        this.runFinally();
    }

    public void runFinally() {
        if(this.compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
        }
    }
}

