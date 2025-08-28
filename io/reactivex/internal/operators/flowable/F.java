package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subscribers.a;

public final class f extends a {
    public volatile Object c;

    public e getIterable() {
        return new e(this);
    }

    @Override  // io.reactivex.subscribers.a
    public void onComplete() {
        this.c = NotificationLite.complete();
    }

    @Override  // io.reactivex.subscribers.a
    public void onError(Throwable throwable0) {
        this.c = NotificationLite.error(throwable0);
    }

    @Override  // io.reactivex.subscribers.a
    public void onNext(Object object0) {
        this.c = object0;
    }
}

