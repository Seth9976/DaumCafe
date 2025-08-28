package com.google.android.gms.measurement.internal;

import u4.s;
import y4.i;

public final class v5 implements Runnable {
    public final s5 b;

    public v5(s5 s50, C5 c50) {
        super();
        this.b = s50;
    }

    @Override
    public final void run() {
        s5 s50 = this.b;
        s50.zzl().zzt();
        s50.k = new j2(s50);
        k k0 = new k(s50);
        k0.zzal();
        s50.c = k0;
        h h0 = s50.zze();
        h0.d = (j)s.checkNotNull(s50.a);
        S4 s40 = new S4(s50);
        s40.zzal();
        s50.i = s40;
        N5 n50 = new N5(s50);  // 初始化器: Lcom/google/android/gms/measurement/internal/p5;-><init>(Lcom/google/android/gms/measurement/internal/s5;)V
        n50.zzal();
        s50.f = n50;
        i4 i40 = new i4(s50);
        i40.zzal();
        s50.h = i40;
        k5 k50 = new k5(s50);
        k50.zzal();
        s50.e = k50;
        s50.d = new Y1(s50);
        if(s50.r != s50.s) {
            s50.zzj().zzg().zza("Not all upload components initialized", s50.r, s50.s);
        }
        s50.m = true;
        s50.zzl().zzt();
        s50.zzf().zzv();
        if(s50.i.zzc.zza() == 0L) {
            s50.i.zzc.zza(((i)s50.zzb()).currentTimeMillis());
        }
        s50.w();
    }
}

