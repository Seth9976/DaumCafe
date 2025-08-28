package com.google.android.gms.internal.measurement;

public final class r6 implements s6 {
    public static final R2 a;

    static {
        r6.a = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza().zza("measurement.collection.log_event_and_bundle_v2", true);
    }

    public r6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.s6
    public final boolean zza() {
        return ((Boolean)r6.a.zza()).booleanValue();
    }
}

