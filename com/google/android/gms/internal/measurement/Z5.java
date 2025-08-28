package com.google.android.gms.internal.measurement;

public final class z5 implements A5 {
    public static final R2 a;

    static {
        z5.a = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza().zza("measurement.service.deferred_first_open", true);
    }

    public z5() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.A5
    public final boolean zza() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.A5
    public final boolean zzb() {
        return ((Boolean)z5.a.zza()).booleanValue();
    }
}

