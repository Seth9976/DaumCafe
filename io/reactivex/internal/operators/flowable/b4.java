package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.subscribers.b;

public final class b4 extends b {
    public final FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber c;
    public boolean d;

    public b4(FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber0) {
        super();
        this.c = flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber0;
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.c.innerComplete();
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.c.innerError(throwable0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        this.d = true;
        this.dispose();
        this.c.innerNext(this);
    }
}

