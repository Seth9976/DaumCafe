package io.reactivex.internal.functions;

import A7.g;
import F7.a;

public final class t implements g {
    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        a.onError(throwable0);
    }
}

