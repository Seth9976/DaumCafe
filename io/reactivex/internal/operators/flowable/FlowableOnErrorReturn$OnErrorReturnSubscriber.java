package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import oe.c;

final class FlowableOnErrorReturn.OnErrorReturnSubscriber extends SinglePostCompleteSubscriber {
    private static final long serialVersionUID = 0xCC15EA83D30F5E22L;
    final o valueSupplier;

    public FlowableOnErrorReturn.OnErrorReturnSubscriber(c c0, o o0) {
        super(c0);
        this.valueSupplier = o0;
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onError(Throwable throwable0) {
        Object object0;
        try {
            object0 = N.requireNonNull(this.valueSupplier.apply(throwable0), "The valueSupplier returned a null value");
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
        ++this.produced;
        this.downstream.onNext(object0);
    }
}

