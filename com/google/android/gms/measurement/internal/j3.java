package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

public final class J3 implements Runnable {
    public final AtomicReference b;
    public final boolean c;
    public final o3 d;

    public J3(o3 o30, AtomicReference atomicReference0, boolean z) {
        super();
        this.b = atomicReference0;
        this.c = z;
        this.d = o30;
    }

    @Override
    public final void run() {
        s4 s40 = this.d.zzo();
        s40.zzt();
        s40.zzu();
        zzo zzo0 = s40.j(false);
        s40.e(new t4(s40, this.b, zzo0, this.c));
    }
}

