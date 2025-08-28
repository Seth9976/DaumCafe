package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.g7;
import java.util.concurrent.Callable;

public final class r2 implements Callable {
    public final n2 b;
    public final String c;

    public r2(n2 n20, String s) {
        super();
        this.b = n20;
        this.c = s;
    }

    @Override
    public final Object call() {
        return new g7("internal.appMetadata", new p2(this.b, this.c));
    }
}

