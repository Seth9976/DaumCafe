package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;

final class FlowableTimer.TimerSubscriber extends AtomicReference implements Runnable, d {
    final c downstream;
    volatile boolean requested;
    private static final long serialVersionUID = 0xD902BD31A5E97959L;

    public FlowableTimer.TimerSubscriber(c c0) {
        super();
        this.downstream = c0;
    }

    @Override  // oe.d
    public void cancel() {
        DisposableHelper.dispose(this);
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            this.requested = true;
        }
    }

    @Override
    public void run() {
        if(this.get() != DisposableHelper.DISPOSED) {
            if(this.requested) {
                this.downstream.onNext(0L);
                this.lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
                return;
            }
            this.lazySet(EmptyDisposable.INSTANCE);
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Can\'t deliver value due to lack of requests");
            this.downstream.onError(missingBackpressureException0);
        }
    }

    public void setResource(b b0) {
        DisposableHelper.trySet(this, b0);
    }
}

