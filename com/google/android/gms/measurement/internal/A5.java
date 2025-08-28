package com.google.android.gms.measurement.internal;

import O2.a;
import y4.i;

public final class a5 implements Runnable {
    public final long b;
    public final b5 c;

    public a5(b5 b50, long v) {
        super();
        this.b = v;
        this.c = b50;
    }

    @Override
    public final void run() {
        b5 b50 = this.c;
        b50.zzt();
        b50.b();
        R1 r10 = b50.zzj().zzp();
        long v = this.b;
        r10.zza("Activity resumed, time", v);
        boolean z = b50.zze().zza(D.zzcj);
        h5 h50 = b50.f;
        if(!z) {
            if(b50.zze().zzv() || b50.zzk().zzn.zza()) {
                h50.d.zzt();
                h50.c.a();
                h50.a = v;
                h50.b = v;
            }
        }
        else if(b50.zze().zzv() || b50.d) {
            h50.d.zzt();
            h50.c.a();
            h50.a = v;
            h50.b = v;
        }
        b5 b51 = (b5)b50.g.b;
        b51.zzt();
        f5 f50 = (f5)b50.g.a;
        if(f50 != null) {
            b51.c.removeCallbacks(f50);
        }
        b51.zzk().zzn.zza(false);
        b51.zzt();
        b51.d = false;
        a a0 = b50.e;
        ((b5)a0.a).zzt();
        b5 b52 = (b5)a0.a;
        if(b52.a.zzac()) {
            a0.g(((i)b52.zzb()).currentTimeMillis(), false);
        }
    }
}

