package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.g;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

public abstract class b implements io.reactivex.disposables.b, o {
    public final AtomicReference b;

    public b() {
        super();
        this.b = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public final void dispose() {
        SubscriptionHelper.cancel(this.b);
    }

    @Override  // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public abstract void onComplete();

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public final void onSubscribe(d d0) {
        AtomicReference atomicReference0 = this.b;
        if(g.setOnce(atomicReference0, d0, this.getClass())) {
            ((d)atomicReference0.get()).request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

