package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

public final class K3 implements Runnable {
    public final long b;
    public final o3 c;

    public K3(o3 o30, long v) {
        super();
        this.b = v;
        this.c = o30;
    }

    @Override
    public final void run() {
        this.c.c(this.b, true);
        this.c.zzo().zza(new AtomicReference());
    }
}

