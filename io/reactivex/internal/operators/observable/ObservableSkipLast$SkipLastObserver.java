package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import v7.H;

final class ObservableSkipLast.SkipLastObserver extends ArrayDeque implements b, H {
    final H downstream;
    private static final long serialVersionUID = 0xCB291257BC42536BL;
    final int skip;
    b upstream;

    public ObservableSkipLast.SkipLastObserver(H h0, int v) {
        super(v);
        this.downstream = h0;
        this.skip = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.skip == this.size()) {
            Object object1 = this.poll();
            this.downstream.onNext(object1);
        }
        this.offer(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

