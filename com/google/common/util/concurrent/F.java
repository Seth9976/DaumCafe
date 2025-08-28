package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

public final class f {
    public final Runnable a;
    public final Executor b;
    public f c;
    public static final f d;

    static {
        f.d = new f();
    }

    public f() {
        super();
        this.a = null;
        this.b = null;
    }

    public f(Runnable runnable0, Executor executor0) {
        super();
        this.a = runnable0;
        this.b = executor0;
    }
}

