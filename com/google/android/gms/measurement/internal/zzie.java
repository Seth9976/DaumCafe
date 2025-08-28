package com.google.android.gms.measurement.internal;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzie extends Enum {
    public static final enum zzie zza;
    public static final enum zzie zzb;
    private static final zzie[] zzc;
    private final zzif.zza[] zzd;

    static {
        zzie.zza = new zzie("STORAGE", 0, new zzif.zza[]{zzif.zza.zza, zzif.zza.zzb});
        zzie.zzb = new zzie("DMA", 1, new zzif.zza[]{zzif.zza.zzc});
        zzie.zzc = new zzie[]{zzie.zza, zzie.zzb};
    }

    private zzie(String s, int v, zzif.zza[] arr_zzif$zza) {
        super(s, v);
        this.zzd = arr_zzif$zza;
    }

    public static zzie[] values() {
        return (zzie[])zzie.zzc.clone();
    }

    public static zzif.zza[] zza(zzie zzie0) {
        return zzie0.zzd;
    }

    public final zzif.zza[] zza() {
        return this.zzd;
    }
}

