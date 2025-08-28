package com.google.android.gms.measurement.internal;

import y4.i;

public final class d5 implements Runnable {
    public final long b;
    public final b5 c;

    public d5(b5 b50, long v) {
        super();
        this.b = v;
        this.c = b50;
    }

    @Override
    public final void run() {
        b5 b50 = this.c;
        b50.zzt();
        b50.b();
        b50.zzj().zzp().zza("Activity paused, time", this.b);
        b5 b51 = (b5)b50.g.b;
        long v = ((i)b51.zzb()).currentTimeMillis();
        f5 f50 = new f5(b50.g, v, this.b);
        b50.g.a = f50;
        b51.c.postDelayed(f50, 2000L);
        if(b50.zze().zzv()) {
            b50.f.c.a();
        }
    }
}

