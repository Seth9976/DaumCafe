package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

public final class a implements Callable {
    public final B b;

    public a(B b0) {
        super();
        this.b = b0;
    }

    @Override
    public final Object call() {
        return new f7(this.b.d);
    }
}

