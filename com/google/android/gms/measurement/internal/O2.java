package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.U4;
import java.util.concurrent.Callable;

public final class o2 implements Callable {
    public final n2 b;
    public final String c;

    public o2(n2 n20, String s) {
        super();
        this.b = n20;
        this.c = s;
    }

    @Override
    public final Object call() {
        return new U4("internal.remoteConfig", new v2(this.b, this.c));
    }
}

