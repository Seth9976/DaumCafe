package com.google.android.gms.measurement.internal;

import u4.s;

public final class v4 implements Runnable {
    public final zzo b;
    public final boolean c;
    public final zznb d;
    public final s4 e;

    public v4(s4 s40, zzo zzo0, boolean z, zznb zznb0) {
        super();
        this.b = zzo0;
        this.c = z;
        this.d = zznb0;
        this.e = s40;
    }

    @Override
    public final void run() {
        s4 s40 = this.e;
        I1 i10 = s40.d;
        if(i10 == null) {
            s40.zzj().zzg().zza("Discarding data. Failed to set user property");
            return;
        }
        s.checkNotNull(this.b);
        s40.c(i10, (this.c ? null : this.d), this.b);
        s40.i();
    }
}

