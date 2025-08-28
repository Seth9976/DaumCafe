package com.google.android.gms.measurement.internal;

import y4.i;

public final class g5 extends s {
    public final h5 e;

    public g5(h5 h50, e3 e30) {
        this.e = h50;
        super(e30);
    }

    @Override  // com.google.android.gms.measurement.internal.s
    public final void zzb() {
        this.e.d.zzt();
        long v = ((i)this.e.d.zzb()).elapsedRealtime();
        this.e.zza(false, false, v);
        this.e.d.zzc().zza(((i)this.e.d.zzb()).elapsedRealtime());
    }
}

