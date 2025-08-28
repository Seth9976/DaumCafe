package com.google.android.gms.internal.measurement;

public final class d6 implements a6 {
    public static final R2 a;

    static {
        d6.a = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza().zza("measurement.gmscore_feature_tracking", true);
    }

    public d6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.a6
    public final boolean zza() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.a6
    public final boolean zzb() {
        return ((Boolean)d6.a.zza()).booleanValue();
    }
}

