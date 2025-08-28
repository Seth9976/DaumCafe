package io.reactivex.internal.operators.mixed;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

final class FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver extends AtomicReference implements d {
    final f parent;
    private static final long serialVersionUID = -8003404460084760287L;

    public FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver(f f0) {
        super();
        this.parent = f0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.d
    public void onComplete() {
        f f0 = this.parent;
        AtomicReference atomicReference0 = f0.f;
        do {
            if(atomicReference0.compareAndSet(this, null)) {
                if(!f0.g) {
                    break;
                }
                Throwable throwable0 = f0.e.terminate();
                if(throwable0 == null) {
                    f0.b.onComplete();
                    return;
                }
                f0.b.onError(throwable0);
                return;
            }
        }
        while(atomicReference0.get() == this);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        f f0 = this.parent;
        AtomicReference atomicReference0 = f0.f;
        while(true) {
            if(!atomicReference0.compareAndSet(this, null)) {
                if(atomicReference0.get() != this) {
                    a.onError(throwable0);
                    return;
                }
            }
            else if(f0.e.addThrowable(throwable0)) {
                if(f0.d) {
                    if(!f0.g) {
                        break;
                    }
                    Throwable throwable1 = f0.e.terminate();
                    f0.b.onError(throwable1);
                    return;
                }
                f0.dispose();
                Throwable throwable2 = f0.e.terminate();
                if(throwable2 == h.TERMINATED) {
                    break;
                }
                f0.b.onError(throwable2);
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

