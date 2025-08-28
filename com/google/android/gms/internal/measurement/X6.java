package com.google.android.gms.internal.measurement;

public final class x6 implements y6 {
    public static final R2 a;
    public static final R2 b;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        w20.zza("measurement.redaction.app_instance_id", true);
        w20.zza("measurement.redaction.client_ephemeral_aiid_generation", true);
        w20.zza("measurement.redaction.config_redacted_fields", true);
        w20.zza("measurement.redaction.device_info", true);
        w20.zza("measurement.redaction.e_tag", true);
        w20.zza("measurement.redaction.enhanced_uid", true);
        w20.zza("measurement.redaction.populate_ephemeral_app_instance_id", true);
        w20.zza("measurement.redaction.google_signals", true);
        w20.zza("measurement.redaction.no_aiid_in_config_request", true);
        x6.a = w20.zza("measurement.redaction.retain_major_os_version", true);
        x6.b = w20.zza("measurement.redaction.scion_payload_generator", true);
        w20.zza("measurement.redaction.upload_redacted_fields", true);
        w20.zza("measurement.redaction.upload_subdomain_override", true);
        w20.zza("measurement.redaction.user_id", true);
    }

    public x6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.y6
    public final boolean zza() {
        return ((Boolean)x6.a.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.y6
    public final boolean zzb() {
        return ((Boolean)x6.b.zza()).booleanValue();
    }
}

