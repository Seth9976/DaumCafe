package io.reactivex.internal.operators.observable;

import A7.f;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.C;
import v7.H;

final class ObservableCreate.CreateEmitter extends AtomicReference implements b, C {
    final H observer;
    private static final long serialVersionUID = 0xD055223086A14AA5L;

    public ObservableCreate.CreateEmitter(H h0) {
        super();
        this.observer = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.C, io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.C
    public void onComplete() {
        if(!this.isDisposed()) {
            try {
                this.observer.onComplete();
            }
            catch(Throwable throwable0) {
                this.dispose();
                throw throwable0;
            }
            this.dispose();
        }
    }

    @Override  // v7.C
    public void onError(Throwable throwable0) {
        if(!this.tryOnError(throwable0)) {
            a.onError(throwable0);
        }
    }

    @Override  // v7.C
    public void onNext(Object object0) {
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        if(!this.isDisposed()) {
            this.observer.onNext(object0);
        }
    }

    @Override  // v7.C
    public C serialize() {
        return new ObservableCreate.SerializedEmitter(this);
    }

    @Override  // v7.C
    public void setCancellable(f f0) {
        this.setDisposable(new CancellableDisposable(f0));
    }

    @Override  // v7.C
    public void setDisposable(b b0) {
        DisposableHelper.set(this, b0);
    }

    @Override
    public String toString() {
        return ObservableCreate.CreateEmitter.class.getSimpleName() + "{" + super.toString() + "}";
    }

    @Override  // v7.C
    public boolean tryOnError(Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if(!this.isDisposed()) {
            try {
                this.observer.onError(throwable0);
            }
            catch(Throwable throwable1) {
                this.dispose();
                throw throwable1;
            }
            this.dispose();
            return true;
        }
        return false;
    }
}

