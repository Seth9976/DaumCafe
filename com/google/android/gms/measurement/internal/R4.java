package com.google.android.gms.measurement.internal;

public final class r4 extends s {
    public final s4 e;

    public r4(s4 s40, D2 d20) {
        this.e = s40;
        super(d20);
    }

    @Override  // com.google.android.gms.measurement.internal.s
    public final void zzb() {
        s4 s40 = this.e;
        s40.zzt();
        if(s40.zzah()) {
            s40.zzj().zzp().zza("Inactivity, disconnecting from the service");
            s40.zzae();
        }
    }
}

