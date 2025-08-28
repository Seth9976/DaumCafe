package io.reactivex.internal.operators.completable;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;

final class CompletableResumeNext.ResumeNextObserver extends AtomicReference implements b, d {
    final d downstream;
    final o errorMapper;
    boolean once;
    private static final long serialVersionUID = 0x45A560C5D483E80EL;

    public CompletableResumeNext.ResumeNextObserver(d d0, o o0) {
        super();
        this.downstream = d0;
        this.errorMapper = o0;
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
        this.downstream.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        g g0;
        if(this.once) {
            this.downstream.onError(throwable0);
            return;
        }
        try {
            this.once = true;
            g0 = (g)N.requireNonNull(this.errorMapper.apply(throwable0), "The errorMapper returned a null CompletableSource");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
        g0.subscribe(this);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this, b0);
    }
}

