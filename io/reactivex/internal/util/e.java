package io.reactivex.internal.util;

import A7.a;
import A7.g;
import java.util.concurrent.CountDownLatch;

public final class e extends CountDownLatch implements a, g {
    public Throwable error;

    public e() {
        super(1);
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        this.error = throwable0;
        this.countDown();
    }

    @Override  // A7.a
    public void run() {
        this.countDown();
    }
}

