package com.google.android.gms.internal.measurement;

public final class y5 implements v5 {
    public static final R2 a;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        w20.zza("measurement.client.consent_state_v1", true);
        w20.zza("measurement.client.3p_consent_state_v1", true);
        w20.zza("measurement.service.consent_state_v1_W36", true);
        y5.a = w20.zza("measurement.service.storage_consent_support_version", 203600L);
    }

    public y5() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.v5
    public final long zza() {
        return (long)(((Long)y5.a.zza()));
    }
}

