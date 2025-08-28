package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.i;
import io.reactivex.subjects.k;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableRepeatWhen.RepeatWhenObserver extends AtomicInteger implements b, H {
    final class InnerRepeatObserver extends AtomicReference implements H {
        private static final long serialVersionUID = 0x2D2B4E5564D98C4AL;

        public InnerRepeatObserver(ObservableRepeatWhen.RepeatWhenObserver observableRepeatWhen$RepeatWhenObserver0) {
            ObservableRepeatWhen.RepeatWhenObserver.this = observableRepeatWhen$RepeatWhenObserver0;
            super();
        }

        @Override  // v7.H
        public void onComplete() {
            ObservableRepeatWhen.RepeatWhenObserver.this.innerComplete();
        }

        @Override  // v7.H
        public void onError(Throwable throwable0) {
            ObservableRepeatWhen.RepeatWhenObserver.this.innerError(throwable0);
        }

        @Override  // v7.H
        public void onNext(Object object0) {
            ObservableRepeatWhen.RepeatWhenObserver.this.innerNext();
        }

        @Override  // v7.H
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }
    }

    volatile boolean active;
    final H downstream;
    final AtomicThrowable error;
    final InnerRepeatObserver inner;
    private static final long serialVersionUID = 802743776666017014L;
    final k signaller;
    final F source;
    final AtomicReference upstream;
    final AtomicInteger wip;

    public ObservableRepeatWhen.RepeatWhenObserver(H h0, k k0, F f0) {
        super();
        this.downstream = h0;
        this.signaller = k0;
        this.source = f0;
        this.wip = new AtomicInteger();
        this.error = new AtomicThrowable();
        this.inner = new InnerRepeatObserver(this);
        this.upstream = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.inner);
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        i.onComplete(this.downstream, this, this.error);
    }

    public void innerError(Throwable throwable0) {
        DisposableHelper.dispose(this.upstream);
        i.onError(this.downstream, throwable0, this, this.error);
    }

    public void innerNext() {
        this.subscribeNext();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.upstream.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        DisposableHelper.replace(this.upstream, null);
        this.active = false;
        this.signaller.onNext(0);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.inner);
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

    public void subscribeNext() {
        if(this.wip.getAndIncrement() == 0) {
            while(true) {
                if(this.isDisposed()) {
                    return;
                }
                if(!this.active) {
                    this.active = true;
                    this.source.subscribe(this);
                }
                if(this.wip.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }
}

