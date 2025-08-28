package com.google.android.gms.measurement.internal;

import u4.s;

public final class y2 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final w2 b;

    public y2(w2 w20, String s) {
        this.b = w20;
        super();
        s.checkNotNull(s);
        this.a = s;
    }

    @Override
    public final void uncaughtException(Thread thread0, Throwable throwable0) {
        __monitor_enter(this);
        try {
            this.b.zzj().zzg().zza(this.a, throwable0);
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
        __monitor_exit(this);
    }
}

