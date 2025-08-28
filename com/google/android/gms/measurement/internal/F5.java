package com.google.android.gms.measurement.internal;

import D0.c;

public final class f5 implements Runnable {
    public final long b;
    public final long c;
    public final c d;

    public f5(c c0, long v, long v1) {
        super();
        this.d = c0;
        this.b = v;
        this.c = v1;
    }

    @Override
    public final void run() {
        ((b5)this.d.b).zzl().zzb(new e5(this));
    }
}

