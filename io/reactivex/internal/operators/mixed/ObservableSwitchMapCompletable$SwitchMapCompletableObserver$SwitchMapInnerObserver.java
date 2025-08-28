package io.reactivex.internal.operators.mixed;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

final class ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver extends AtomicReference implements d {
    final p parent;
    private static final long serialVersionUID = -8003404460084760287L;

    public ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver(p p0) {
        super();
        this.parent = p0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.d
    public void onComplete() {
        p p0 = this.parent;
        AtomicReference atomicReference0 = p0.f;
        do {
            if(atomicReference0.compareAndSet(this, null)) {
                if(!p0.g) {
                    break;
                }
                Throwable throwable0 = p0.e.terminate();
                if(throwable0 == null) {
                    p0.b.onComplete();
                    return;
                }
                p0.b.onError(throwable0);
                return;
            }
        }
        while(atomicReference0.get() == this);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        p p0 = this.parent;
        AtomicReference atomicReference0 = p0.f;
        while(true) {
            if(!atomicReference0.compareAndSet(this, null)) {
                if(atomicReference0.get() != this) {
                    a.onError(throwable0);
                    return;
                }
            }
            else if(p0.e.addThrowable(throwable0)) {
                if(p0.d) {
                    if(!p0.g) {
                        break;
                    }
                    Throwable throwable1 = p0.e.terminate();
                    p0.b.onError(throwable1);
                    return;
                }
                p0.dispose();
                Throwable throwable2 = p0.e.terminate();
                if(throwable2 == h.TERMINATED) {
                    break;
                }
                p0.b.onError(throwable2);
                return;
            }
            else {
                a.onError(throwable0);
                return;
            }
        }
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

