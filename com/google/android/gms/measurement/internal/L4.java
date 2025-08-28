package com.google.android.gms.measurement.internal;

public final class l4 implements Runnable {
    public final k4 b;
    public final k4 c;
    public final long d;
    public final boolean e;
    public final j4 f;

    public l4(j4 j40, k4 k40, k4 k41, long v, boolean z) {
        super();
        this.b = k40;
        this.c = k41;
        this.d = v;
        this.e = z;
        this.f = j40;
    }

    @Override
    public final void run() {
        this.f.d(this.b, this.c, this.d, this.e, null);
    }
}

