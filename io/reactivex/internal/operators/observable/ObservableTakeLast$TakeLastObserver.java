package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import v7.H;

final class ObservableTakeLast.TakeLastObserver extends ArrayDeque implements b, H {
    volatile boolean cancelled;
    final int count;
    final H downstream;
    private static final long serialVersionUID = 7240042530241604978L;
    b upstream;

    public ObservableTakeLast.TakeLastObserver(H h0, int v) {
        super();
        this.downstream = h0;
        this.count = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        H h0 = this.downstream;
        while(true) {
            if(this.cancelled) {
                return;
            }
            Object object0 = this.poll();
            if(object0 == null) {
                if(!this.cancelled) {
                    h0.onComplete();
                }
                return;
            }
            h0.onNext(object0);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.count == this.size()) {
            this.poll();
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

