package com.google.android.gms.measurement.internal;

public final class n4 implements Runnable {
    public final long b;
    public final j4 c;

    public n4(j4 j40, long v) {
        super();
        this.b = v;
        this.c = j40;
    }

    @Override
    public final void run() {
        this.c.zzc().zza(this.b);
        this.c.e = null;
    }
}

