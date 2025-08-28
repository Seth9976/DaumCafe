package com.google.android.gms.measurement.internal;

public final class u implements Runnable {
    public final e3 b;
    public final s c;

    public u(s s0, e3 e30) {
        super();
        this.b = e30;
        this.c = s0;
    }

    @Override
    public final void run() {
        this.b.zzd();
        if(e.zza()) {
            this.b.zzl().zzb(this);
            return;
        }
        boolean z = this.c.zzc();
        this.c.c = 0L;
        if(z) {
            this.c.zzb();
        }
    }
}

