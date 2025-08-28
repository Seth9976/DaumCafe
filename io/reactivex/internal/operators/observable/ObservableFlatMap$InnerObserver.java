package io.reactivex.internal.operators.observable;

import C7.j;
import C7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableFlatMap.InnerObserver extends AtomicReference implements H {
    volatile boolean done;
    int fusionMode;
    final long id;
    final ObservableFlatMap.MergeObserver parent;
    volatile o queue;
    private static final long serialVersionUID = 0xC01393A8D0182FD9L;

    public ObservableFlatMap.InnerObserver(ObservableFlatMap.MergeObserver observableFlatMap$MergeObserver0, long v) {
        super();
        this.id = v;
        this.parent = observableFlatMap$MergeObserver0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.H
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.parent.errors.addThrowable(throwable0)) {
            ObservableFlatMap.MergeObserver observableFlatMap$MergeObserver0 = this.parent;
            if(!observableFlatMap$MergeObserver0.delayErrors) {
                observableFlatMap$MergeObserver0.disposeAll();
            }
            this.done = true;
            this.parent.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.fusionMode == 0) {
            this.parent.tryEmit(object0, this);
            return;
        }
        this.parent.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0) && b0 instanceof j) {
            int v = ((j)b0).requestFusion(7);
            if(v == 1) {
                this.fusionMode = 1;
                this.queue = (j)b0;
                this.done = true;
                this.parent.drain();
                return;
            }
            if(v == 2) {
                this.fusionMode = 2;
                this.queue = (j)b0;
            }
        }
    }
}

