package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.c;

public final class f extends c {
    public volatile Object c;

    public e getIterable() {
        return new e(this);
    }

    @Override  // io.reactivex.observers.c
    public void onComplete() {
        this.c = NotificationLite.complete();
    }

    @Override  // io.reactivex.observers.c
    public void onError(Throwable throwable0) {
        this.c = NotificationLite.error(throwable0);
    }

    @Override  // io.reactivex.observers.c
    public void onNext(Object object0) {
        this.c = object0;
    }
}

