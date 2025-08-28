package com.google.android.gms.internal.measurement;

public final class w6 implements t6 {
    public static final R2 a;
    public static final R2 b;
    public static final R2 c;
    public static final R2 d;
    public static final R2 e;
    public static final R2 f;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        w6.a = w20.zza("measurement.rb.attribution.client2", true);
        w6.b = w20.zza("measurement.rb.attribution.dma_fix", false);
        w6.c = w20.zza("measurement.rb.attribution.followup1.service", false);
        w6.d = w20.zza("measurement.rb.attribution.service", true);
        w6.e = w20.zza("measurement.rb.attribution.enable_trigger_redaction", true);
        w6.f = w20.zza("measurement.rb.attribution.uuid_generation", true);
        w20.zza("measurement.id.rb.attribution.dma_fix", 0L);
    }

    public w6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zza() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zzb() {
        return ((Boolean)w6.a.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zzc() {
        return ((Boolean)w6.b.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zzd() {
        return ((Boolean)w6.c.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zze() {
        return ((Boolean)w6.d.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zzf() {
        return ((Boolean)w6.e.zza()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.t6
    public final boolean zzg() {
        return ((Boolean)w6.f.zza()).booleanValue();
    }
}

