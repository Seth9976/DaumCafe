package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

abstract class ObservableSampleWithObservable.SampleMainObserver extends AtomicReference implements b, H {
    final H downstream;
    final AtomicReference other;
    final F sampler;
    private static final long serialVersionUID = 0xCF2EF70693764EADL;
    b upstream;

    public ObservableSampleWithObservable.SampleMainObserver(H h0, F f0) {
        super();
        this.other = new AtomicReference();
        this.downstream = h0;
        this.sampler = f0;
    }

    public void complete() {
        this.upstream.dispose();
        this.completion();
    }

    public abstract void completion();

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.other);
        this.upstream.dispose();
    }

    public void emit() {
        Object object0 = this.getAndSet(null);
        if(object0 != null) {
            this.downstream.onNext(object0);
        }
    }

    public void error(Throwable throwable0) {
        this.upstream.dispose();
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.other.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.H
    public void onComplete() {
        DisposableHelper.dispose(this.other);
        this.completion();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        DisposableHelper.dispose(this.other);
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.lazySet(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
            if(this.other.get() == null) {
                K2 k20 = new K2(this);
                this.sampler.subscribe(k20);
            }
        }
    }

    public abstract void run();

    public boolean setOther(b b0) {
        return DisposableHelper.setOnce(this.other, b0);
    }
}

