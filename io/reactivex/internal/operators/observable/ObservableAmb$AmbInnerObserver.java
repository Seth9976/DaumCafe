package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableAmb.AmbInnerObserver extends AtomicReference implements H {
    final H downstream;
    final int index;
    final o parent;
    private static final long serialVersionUID = 0xEF8A929D55EBD234L;
    boolean won;

    public ObservableAmb.AmbInnerObserver(o o0, int v, H h0) {
        super();
        this.parent = o0;
        this.index = v;
        this.downstream = h0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.won) {
            this.downstream.onComplete();
            return;
        }
        if(this.parent.win(this.index)) {
            this.won = true;
            this.downstream.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.won) {
            this.downstream.onError(throwable0);
            return;
        }
        if(this.parent.win(this.index)) {
            this.won = true;
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.won) {
            this.downstream.onNext(object0);
            return;
        }
        if(this.parent.win(this.index)) {
            this.won = true;
            this.downstream.onNext(object0);
            return;
        }
        ((b)this.get()).dispose();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

