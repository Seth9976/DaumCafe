package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.Callable;

public final class x implements Callable {
    public final long b;
    public final String c;
    public final B d;

    public x(B b0, long v, String s) {
        super();
        this.d = b0;
        this.b = v;
        this.c = s;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public Void call() {
        B b0 = this.d;
        if(b0.n == null || !b0.n.e.get()) {
            b0.i.writeToLog(this.b, this.c);
        }
        return null;
    }
}

