package com.google.android.gms.internal.measurement;

public final class k6 implements l6 {
    public static final R2 a;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        w20.zza("measurement.sdk.collection.enable_extend_user_property_size", true);
        w20.zza("measurement.sdk.collection.last_deep_link_referrer2", true);
        k6.a = w20.zza("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        w20.zza("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    public k6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.l6
    public final boolean zza() {
        return ((Boolean)k6.a.zza()).booleanValue();
    }
}

