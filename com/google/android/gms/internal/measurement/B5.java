package com.google.android.gms.internal.measurement;

public final class b5 extends Z4 {
    @Override  // com.google.android.gms.internal.measurement.Z4
    public final int a(Y4 y40) {
        return y40.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.Z4
    public final void c(Object object0, Object object1) {
        ((Q3)object0).zzb = (Y4)object1;
    }

    @Override  // com.google.android.gms.internal.measurement.Z4
    public final Y4 d(Object object0) {
        Y4 y40 = ((Q3)object0).zzb;
        if(y40 == Y4.zzc()) {
            y40 = Y4.d();
            ((Q3)object0).zzb = y40;
        }
        return y40;
    }

    @Override  // com.google.android.gms.internal.measurement.Z4
    public final Y4 e(Object object0) {
        return ((Q3)object0).zzb;
    }

    @Override  // com.google.android.gms.internal.measurement.Z4
    public final void f(Object object0) {
        ((Q3)object0).zzb.zze();
    }
}

