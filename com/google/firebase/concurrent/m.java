package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final class m implements Callable {
    public final int b;
    public final Runnable c;
    public final Object d;

    public m(Runnable runnable0, Object object0, int v) {
        this.b = v;
        this.c = runnable0;
        this.d = object0;
        super();
    }

    @Override
    public final Object call() {
        if(this.b != 0) {
            this.c.run();
            return this.d;
        }
        this.c.run();
        return this.d;
    }
}

