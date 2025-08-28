package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

final class MaybeOnErrorNext.OnErrorNextMaybeObserver extends AtomicReference implements b, t {
    final boolean allowFatal;
    final t downstream;
    final o resumeFunction;
    private static final long serialVersionUID = 0x1C20005A00F70A2CL;

    public MaybeOnErrorNext.OnErrorNextMaybeObserver(t t0, o o0, boolean z) {
        super();
        this.downstream = t0;
        this.resumeFunction = o0;
        this.allowFatal = z;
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
        this.downstream.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        w w0;
        if(!this.allowFatal && !(throwable0 instanceof Exception)) {
            this.downstream.onError(throwable0);
            return;
        }
        try {
            w0 = (w)N.requireNonNull(this.resumeFunction.apply(throwable0), "The resumeFunction returned a null MaybeSource");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
        DisposableHelper.replace(this, null);
        ((q)w0).subscribe(new D0(this, this.downstream));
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

