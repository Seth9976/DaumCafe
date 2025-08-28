package io.reactivex.internal.observers;

import C7.o;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class InnerQueuedObserver extends AtomicReference implements b, H {
    volatile boolean done;
    int fusionMode;
    final j parent;
    final int prefetch;
    o queue;
    private static final long serialVersionUID = 0xB4D24C6F8C4D0573L;

    public InnerQueuedObserver(j j0, int v) {
        super();
        this.parent = j0;
        this.prefetch = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    public boolean isDone() {
        return this.done;
    }

    @Override  // v7.H
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.parent.innerError(this, throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.fusionMode == 0) {
            this.parent.innerNext(this, object0);
            return;
        }
        this.parent.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            if(b0 instanceof C7.j) {
                int v = ((C7.j)b0).requestFusion(3);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (C7.j)b0;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (C7.j)b0;
                    return;
                }
            }
            this.queue = io.reactivex.internal.util.o.createQueue(-this.prefetch);
        }
    }

    public o queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}

