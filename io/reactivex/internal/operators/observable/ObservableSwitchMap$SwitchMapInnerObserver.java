package io.reactivex.internal.operators.observable;

import C7.j;
import C7.o;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableSwitchMap.SwitchMapInnerObserver extends AtomicReference implements H {
    final int bufferSize;
    volatile boolean done;
    final long index;
    final ObservableSwitchMap.SwitchMapObserver parent;
    volatile o queue;
    private static final long serialVersionUID = 0x3540C639803A63B9L;

    public ObservableSwitchMap.SwitchMapInnerObserver(ObservableSwitchMap.SwitchMapObserver observableSwitchMap$SwitchMapObserver0, long v, int v1) {
        super();
        this.parent = observableSwitchMap$SwitchMapObserver0;
        this.index = v;
        this.bufferSize = v1;
    }

    public void cancel() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.index == this.parent.unique) {
            this.done = true;
            this.parent.drain();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.parent.innerError(this, throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.index == this.parent.unique) {
            if(object0 != null) {
                this.queue.offer(object0);
            }
            this.parent.drain();
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            if(b0 instanceof j) {
                int v = ((j)b0).requestFusion(7);
                if(v == 1) {
                    this.queue = (j)b0;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if(v == 2) {
                    this.queue = (j)b0;
                    return;
                }
            }
            this.queue = new io.reactivex.internal.queue.b(this.bufferSize);
        }
    }
}

