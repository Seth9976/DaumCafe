package com.google.android.gms.measurement.internal;

import java.util.Map;

public final class f4 implements Runnable {
    public final g4 b;
    public final int c;
    public final Exception d;
    public final byte[] e;
    public final Map f;

    public f4(g4 g40, int v, Exception exception0, byte[] arr_b, Map map0) {
        super();
        this.b = g40;
        this.c = v;
        this.d = exception0;
        this.e = arr_b;
        this.f = map0;
    }

    @Override
    public final void run() {
        ((F2)this.b.c).zza(this.b.d, this.c, this.d, this.e, this.f);
    }
}

