package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

public final class x3 implements Runnable {
    public final AtomicReference b;
    public final o3 c;

    public x3(o3 o30, AtomicReference atomicReference0) {
        super();
        this.b = atomicReference0;
        this.c = o30;
    }

    @Override
    public final void run() {
        AtomicReference atomicReference0 = this.b;
        __monitor_enter(atomicReference0);
        try {
            h h0 = this.c.zze();
            String s = this.c.zzg().b();
            h0.getClass();
            Boolean boolean0 = Boolean.valueOf(h0.zzf(s, D.zzak));
            this.b.set(boolean0);
            goto label_11;
        }
        catch(Throwable throwable0) {
            try {
                this.b.notify();
                throw throwable0;
            label_11:
                this.b.notify();
                goto label_16;
            }
            catch(Throwable throwable1) {
            }
        }
        __monitor_exit(atomicReference0);
        throw throwable1;
    label_16:
        __monitor_exit(atomicReference0);
    }
}

