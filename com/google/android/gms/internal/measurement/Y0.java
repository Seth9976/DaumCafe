package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

public final class y0 implements Callable {
    public final B b;

    public y0(B b0) {
        super();
        this.b = b0;
    }

    @Override
    public final Object call() {
        return new e4(this.b.c);
    }
}

