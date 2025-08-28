package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableTakeUntil.TakeUntilMainObserver extends AtomicInteger implements b, H {
    final class OtherObserver extends AtomicReference implements H {
        private static final long serialVersionUID = 0x875AC1397AD30441L;

        public OtherObserver(ObservableTakeUntil.TakeUntilMainObserver observableTakeUntil$TakeUntilMainObserver0) {
            ObservableTakeUntil.TakeUntilMainObserver.this = observableTakeUntil$TakeUntilMainObserver0;
            super();
        }

        @Override  // v7.H
        public void onComplete() {
            ObservableTakeUntil.TakeUntilMainObserver.this.otherComplete();
        }

        @Override  // v7.H
        public void onError(Throwable throwable0) {
            ObservableTakeUntil.TakeUntilMainObserver.this.otherError(throwable0);
        }

        @Override  // v7.H
        public void onNext(Object object0) {
            DisposableHelper.dispose(this);
            ObservableTakeUntil.TakeUntilMainObserver.this.otherComplete();
        }

        @Override  // v7.H
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    final H downstream;
    final AtomicThrowable error;
    final OtherObserver otherObserver;
    private static final long serialVersionUID = 0x13AFB1A8379F6A45L;
    final AtomicReference upstream;

    public ObservableTakeUntil.TakeUntilMainObserver(H h0) {
        super();
        this.downstream = h0;
        this.upstream = new AtomicReference();
        this.otherObserver = new OtherObserver(this);
        this.error = new AtomicThrowable();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.otherObserver);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.upstream.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        DisposableHelper.dispose(this.otherObserver);
        i.onComplete(this.downstream, this, this.error);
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
        DisposableHelper.setOnce(this.upstream, b0);
    }

    public void otherComplete() {
        DisposableHelper.dispose(this.upstream);
        i.onComplete(this.downstream, this, this.error);
    }

    public void otherError(Throwable throwable0) {
        DisposableHelper.dispose(this.upstream);
        i.onError(this.downstream, throwable0, this, this.error);
    }
}

