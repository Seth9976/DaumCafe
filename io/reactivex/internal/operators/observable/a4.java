package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.observers.d;

public final class a4 extends d {
    public final ObservableWindowBoundarySupplier.WindowBoundaryMainObserver c;
    public boolean d;

    public a4(ObservableWindowBoundarySupplier.WindowBoundaryMainObserver observableWindowBoundarySupplier$WindowBoundaryMainObserver0) {
        super();
        this.c = observableWindowBoundarySupplier$WindowBoundaryMainObserver0;
    }

    @Override  // io.reactivex.observers.d
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.c.innerComplete();
    }

    @Override  // io.reactivex.observers.d
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.c.innerError(throwable0);
    }

    @Override  // io.reactivex.observers.d
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        this.d = true;
        this.dispose();
        this.c.innerNext(this);
    }
}

