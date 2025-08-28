package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.b7;
import java.util.concurrent.Callable;

public final class q2 implements Callable {
    public final n2 b;

    public q2(n2 n20) {
        super();
        this.b = n20;
    }

    @Override
    public final Object call() {
        return new b7(this.b.k);
    }
}

