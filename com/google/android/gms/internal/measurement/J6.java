package com.google.android.gms.internal.measurement;

public final class j6 implements g6 {
    public static final R2 a;
    public static final R2 b;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        j6.a = w20.zza("measurement.item_scoped_custom_parameters.client", true);
        j6.b = w20.zza("measurement.item_scoped_custom_parameters.service", false);
        w20.zza("measurement.id.item_scoped_custom_parameters.service", 0L);
    }

    public j6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.g6
    public final boolean zza() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.g6
    public final boolean zzb() {
        return ((Boolean)j6.a.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.g6
    public final boolean zzc() {
        return ((Boolean)j6.b.zza()).booleanValue();
    }
}

