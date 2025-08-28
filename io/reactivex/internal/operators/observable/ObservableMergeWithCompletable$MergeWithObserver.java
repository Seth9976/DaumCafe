package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.d;

final class ObservableMergeWithCompletable.MergeWithObserver extends AtomicInteger implements b, H {
    static final class OtherObserver extends AtomicReference implements d {
        final ObservableMergeWithCompletable.MergeWithObserver parent;
        private static final long serialVersionUID = -2935427570954647017L;

        public OtherObserver(ObservableMergeWithCompletable.MergeWithObserver observableMergeWithCompletable$MergeWithObserver0) {
            super();
            this.parent = observableMergeWithCompletable$MergeWithObserver0;
        }

        @Override  // v7.d
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            this.parent.otherError(throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final H downstream;
    final AtomicThrowable error;
    final AtomicReference mainDisposable;
    volatile boolean mainDone;
    volatile boolean otherDone;
    final OtherObserver otherObserver;
    private static final long serialVersionUID = 0xC042756724718909L;

    public ObservableMergeWithCompletable.MergeWithObserver(H h0) {
        super();
        this.downstream = h0;
        this.mainDisposable = new AtomicReference();
        this.otherObserver = new OtherObserver(this);
        this.error = new AtomicThrowable();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.mainDisposable.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        this.mainDone = true;
        if(this.otherDone) {
            i.onComplete(this.downstream, this, this.error);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.otherObserver);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        i.onNext(this.downstream, object0, this, this.error);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.mainDisposable, b0);
    }

    public void otherComplete() {
        this.otherDone = true;
        if(this.mainDone) {
            i.onComplete(this.downstream, this, this.error);
        }
    }

    public void otherError(Throwable throwable0) {
        DisposableHelper.dispose(this.mainDisposable);
        i.onError(this.downstream, throwable0, this, this.error);
    }
}

