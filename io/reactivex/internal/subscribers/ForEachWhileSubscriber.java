package io.reactivex.internal.subscribers;

import A7.a;
import A7.g;
import A7.q;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

public final class ForEachWhileSubscriber extends AtomicReference implements b, o {
    boolean done;
    final a onComplete;
    final g onError;
    final q onNext;
    private static final long serialVersionUID = -4403180040475402120L;

    public ForEachWhileSubscriber(q q0, g g0, a a0) {
        super();
        this.onNext = q0;
        this.onError = g0;
        this.onComplete = a0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        try {
            this.done = true;
            this.onComplete.run();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            F7.a.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            F7.a.onError(throwable0);
            return;
        }
        try {
            this.done = true;
            this.onError.accept(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            F7.a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
        }
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        try {
            if(!this.onNext.test(object0)) {
                goto label_9;
            }
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.dispose();
            this.onError(throwable0);
        }
        return;
    label_9:
        this.dispose();
        this.onComplete();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}

