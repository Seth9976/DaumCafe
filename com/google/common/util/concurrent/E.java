package com.google.common.util.concurrent;

import com.google.common.base.j0;

public final class e {
    public final Throwable a;
    public static final e b;

    static {
        e.b = new e(new AbstractFuture.Failure.1("Failure occurred while trying to finish a future."));
    }

    public e(Throwable throwable0) {
        super();
        this.a = (Throwable)j0.checkNotNull(throwable0);
    }
}

