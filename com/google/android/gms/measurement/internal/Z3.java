package com.google.android.gms.measurement.internal;

import com.google.common.util.concurrent.R0;

public final class z3 implements R0 {
    public final zzmh a;
    public final o3 b;

    public z3(o3 o30, zzmh zzmh0) {
        super();
        this.a = zzmh0;
        this.b = o30;
    }

    @Override  // com.google.common.util.concurrent.R0
    public final void onFailure(Throwable throwable0) {
        this.b.zzt();
        this.b.i = false;
        this.b.l();
        this.b.zzj().zzg().zza("registerTriggerAsync failed with throwable", throwable0);
    }

    @Override  // com.google.common.util.concurrent.R0
    public final void onSuccess(Object object0) {
        this.b.zzt();
        this.b.i = false;
        this.b.l();
        this.b.zzj().zzc().zza("registerTriggerAsync ran. uri", this.a.zza);
    }
}

