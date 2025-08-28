package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.V5;
import y4.i;

public final class h5 {
    public long a;
    public long b;
    public final g5 c;
    public final b5 d;

    public h5(b5 b50) {
        this.d = b50;
        super();
        this.c = new g5(this, b50.a);
        long v = ((i)b50.zzb()).elapsedRealtime();
        this.a = v;
        this.b = v;
    }

    public final boolean zza(boolean z, boolean z1, long v) {
        b5 b50 = this.d;
        b50.zzt();
        b50.zzu();
        if(!V5.zza() || !b50.zze().zza(D.zzbl) || b50.a.zzac()) {
            b2 b20 = b50.zzk();
            long v1 = ((i)b50.zzb()).currentTimeMillis();
            b20.zzk.zza(v1);
        }
        long v2 = v - this.a;
        if(!z && v2 < 1000L) {
            b50.zzj().zzp().zza("Screen exposed for less than 1000 ms. Event not sent. time", v2);
            return false;
        }
        if(!z1) {
            v2 = v - this.b;
            this.b = v;
        }
        b50.zzj().zzp().zza("Recording user engagement, ms", v2);
        Bundle bundle0 = new Bundle();
        bundle0.putLong("_et", v2);
        boolean z2 = b50.zze().zzv();
        H5.zza(b50.zzn().zza(!z2), bundle0, true);
        if(!z1) {
            b50.zzm().o("auto", "_e", bundle0);
        }
        this.a = v;
        this.c.a();
        this.c.zza(3600000L);
        return true;
    }
}

