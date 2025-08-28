package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final class l implements Callable {
    public final int b;
    public final Runnable c;

    public l(Runnable runnable0, int v) {
        this.b = v;
        this.c = runnable0;
        super();
    }

    @Override
    public final Object call() {
        if(this.b != 0) {
            this.c.run();
            return null;
        }
        this.c.run();
        return null;
    }
}

