package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import oe.c;

final class FlowableMapNotification.MapNotificationSubscriber extends SinglePostCompleteSubscriber {
    final Callable onCompleteSupplier;
    final o onErrorMapper;
    final o onNextMapper;
    private static final long serialVersionUID = 0x2643427FA3E3E9FCL;

    public FlowableMapNotification.MapNotificationSubscriber(c c0, o o0, o o1, Callable callable0) {
        super(c0);
        this.onNextMapper = o0;
        this.onErrorMapper = o1;
        this.onCompleteSupplier = callable0;
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onComplete() {
        Object object0;
        try {
            object0 = N.requireNonNull(this.onCompleteSupplier.call(), "The onComplete publisher returned is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
        this.complete(object0);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onError(Throwable throwable0) {
        Object object0;
        try {
            object0 = N.requireNonNull(this.onErrorMapper.apply(throwable0), "The onError publisher returned is null");
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
        this.complete(object0);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onNext(Object object0) {
        Object object1;
        try {
            object1 = N.requireNonNull(this.onNextMapper.apply(object0), "The onNext publisher returned is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
        ++this.produced;
        this.downstream.onNext(object1);
    }
}

