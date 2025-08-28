package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import java.util.ArrayList;
import v7.H;

final class ObservableReplay.UnboundedReplayBuffer extends ArrayList implements A2 {
    private static final long serialVersionUID = 0x62057D556FA2A2D8L;
    volatile int size;

    public ObservableReplay.UnboundedReplayBuffer(int v) {
        super(v);
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public void complete() {
        this.add(NotificationLite.complete());
        ++this.size;
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public void error(Throwable throwable0) {
        this.add(NotificationLite.error(throwable0));
        ++this.size;
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public void next(Object object0) {
        this.add(object0);
        ++this.size;
    }

    @Override  // io.reactivex.internal.operators.observable.A2
    public void replay(ObservableReplay.InnerDisposable observableReplay$InnerDisposable0) {
        if(observableReplay$InnerDisposable0.getAndIncrement() != 0) {
            return;
        }
        H h0 = observableReplay$InnerDisposable0.child;
        int v = 1;
        do {
            if(observableReplay$InnerDisposable0.isDisposed()) {
                return;
            }
            int v1 = this.size;
            Integer integer0 = (Integer)observableReplay$InnerDisposable0.index();
            int v2;
            for(v2 = integer0 == null ? 0 : ((int)integer0); v2 < v1; ++v2) {
                if(NotificationLite.accept(this.get(v2), h0)) {
                    return;
                }
                if(observableReplay$InnerDisposable0.isDisposed()) {
                    return;
                }
            }
            observableReplay$InnerDisposable0.index = v2;
            v = observableReplay$InnerDisposable0.addAndGet(-v);
        }
        while(v != 0);
    }
}

