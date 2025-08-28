package io.reactivex.internal.subscribers;

import F7.a;

public final class d extends c {
    public d() {
        super();
    }

    @Override  // io.reactivex.internal.subscribers.c
    public void onError(Throwable throwable0) {
        if(this.b == null) {
            this.c = throwable0;
        }
        else {
            a.onError(throwable0);
        }
        this.countDown();
    }

    @Override  // io.reactivex.internal.subscribers.c
    public void onNext(Object object0) {
        if(this.b == null) {
            this.b = object0;
            this.d.cancel();
            this.countDown();
        }
    }
}

