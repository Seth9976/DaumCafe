package com.google.android.gms.measurement.internal;

public final class q4 implements Runnable {
    public final k4 b;
    public final long c;
    public final j4 d;

    public q4(j4 j40, k4 k40, long v) {
        super();
        this.b = k40;
        this.c = v;
        this.d = j40;
    }

    @Override
    public final void run() {
        this.d.e(this.b, false, this.c);
        this.d.e = null;
        s4 s40 = this.d.zzo();
        s40.zzt();
        s40.zzu();
        s40.e(new D4(s40, null));
    }
}

