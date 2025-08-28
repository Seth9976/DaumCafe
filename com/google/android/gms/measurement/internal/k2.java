package com.google.android.gms.measurement.internal;

public final class K2 implements Runnable {
    public final zzae b;
    public final zzo c;
    public final H2 d;

    public K2(H2 h20, zzae zzae0, zzo zzo0) {
        super();
        this.b = zzae0;
        this.c = zzo0;
        this.d = h20;
    }

    @Override
    public final void run() {
        H2 h20 = this.d;
        h20.a.I();
        zzae zzae0 = this.b;
        zzo zzo0 = this.c;
        if(zzae0.zzc.zza() == null) {
            h20.a.i(zzae0, zzo0);
            return;
        }
        h20.a.z(zzae0, zzo0);
    }
}

