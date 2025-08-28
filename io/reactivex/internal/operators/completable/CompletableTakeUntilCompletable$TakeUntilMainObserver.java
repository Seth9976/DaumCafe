package io.reactivex.internal.operators.completable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

final class CompletableTakeUntilCompletable.TakeUntilMainObserver extends AtomicReference implements b, d {
    static final class OtherObserver extends AtomicReference implements d {
        final CompletableTakeUntilCompletable.TakeUntilMainObserver parent;
        private static final long serialVersionUID = 0x47D5C91FDD74042EL;

        public OtherObserver(CompletableTakeUntilCompletable.TakeUntilMainObserver completableTakeUntilCompletable$TakeUntilMainObserver0) {
            super();
            this.parent = completableTakeUntilCompletable$TakeUntilMainObserver0;
        }

        @Override  // v7.d
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            this.parent.innerError(throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final d downstream;
    final AtomicBoolean once;
    final OtherObserver other;
    private static final long serialVersionUID = 0x3107C76F99BCC0DBL;

    public CompletableTakeUntilCompletable.TakeUntilMainObserver(d d0) {
        super();
        this.downstream = d0;
        this.other = new OtherObserver(this);
        this.once = new AtomicBoolean();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.other);
        }
    }

    public void innerComplete() {
        if(this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }
    }

    public void innerError(Throwable throwable0) {
        if(this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.once.get();
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        if(this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

