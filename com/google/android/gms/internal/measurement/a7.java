package com.google.android.gms.internal.measurement;

public final class a7 implements Y6 {
    public static final R2 a;

    static {
        a7.a = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza().zza("measurement.collection.service.update_with_analytics_fix", false);
    }

    public a7() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.Y6
    public final boolean zza() {
        return ((Boolean)a7.a.zza()).booleanValue();
    }
}

