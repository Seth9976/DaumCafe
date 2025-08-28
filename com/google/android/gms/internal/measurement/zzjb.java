package com.google.android.gms.internal.measurement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class zzjb extends Enum {
    public static final enum zzjb zza;
    public static final enum zzjb zzb;
    public static final enum zzjb zzc;
    public static final enum zzjb zzd;
    private static final zzjb[] zze;
    private final boolean zzf;

    static {
        zzjb.zza = new zzjb("SCALAR", 0, false);
        zzjb.zzb = new zzjb("VECTOR", 1, true);
        zzjb.zzc = new zzjb("PACKED_VECTOR", 2, true);
        zzjb.zzd = new zzjb("MAP", 3, false);
        zzjb.zze = new zzjb[]{zzjb.zza, zzjb.zzb, zzjb.zzc, zzjb.zzd};
    }

    private zzjb(String s, int v, boolean z) {
        super(s, v);
        this.zzf = z;
    }

    public static zzjb[] values() {
        return (zzjb[])zzjb.zze.clone();
    }
}

