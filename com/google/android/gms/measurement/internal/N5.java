package com.google.android.gms.measurement.internal;

public final class n5 extends s {
    public final k5 e;

    public n5(k5 k50, D2 d20) {
        this.e = k50;
        super(d20);
    }

    @Override  // com.google.android.gms.measurement.internal.s
    public final void zzb() {
        this.e.zzu();
        this.e.zzj().zzp().zza("Starting upload from DelayedRunnable");
        this.e.b.K();
    }
}

