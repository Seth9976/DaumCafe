package com.google.android.gms.internal.measurement;

public final class e6 implements f6 {
    public static final R2 a;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        e6.a = w20.zza("measurement.increase_param_lengths", false);
        w20.zza("measurement.id.increase_param_lengths", 0L);
    }

    public e6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.f6
    public final boolean zza() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.f6
    public final boolean zzb() {
        return ((Boolean)e6.a.zza()).booleanValue();
    }
}

