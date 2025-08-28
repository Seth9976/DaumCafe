package com.google.android.gms.internal.measurement;

public final class q6 implements n6 {
    public static final R2 a;
    public static final R2 b;
    public static final R2 c;
    public static final R2 d;
    public static final R2 e;

    static {
        W2 w20 = new W2(O2.zza("com.google.android.gms.measurement")).zzb().zza();
        q6.a = w20.zza("measurement.test.boolean_flag", false);
        q6.b = w20.zza("measurement.test.double_flag", -3.0);
        q6.c = w20.zza("measurement.test.int_flag", -2L);
        q6.d = w20.zza("measurement.test.long_flag", -1L);
        q6.e = w20.zza("measurement.test.string_flag", "---");
    }

    public q6() {
        super();
    }

    @Override  // com.google.android.gms.internal.measurement.n6
    public final double zza() {
        return (double)(((Double)q6.b.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.n6
    public final long zzb() {
        return (long)(((Long)q6.c.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.n6
    public final long zzc() {
        return (long)(((Long)q6.d.zza()));
    }

    @Override  // com.google.android.gms.internal.measurement.n6
    public final String zzd() {
        return (String)q6.e.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.n6
    public final boolean zze() {
        return ((Boolean)q6.a.zza()).booleanValue();
    }
}

