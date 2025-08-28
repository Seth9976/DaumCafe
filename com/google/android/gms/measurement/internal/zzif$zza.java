package com.google.android.gms.measurement.internal;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzif.zza extends Enum {
    public static final enum zzif.zza zza;
    public static final enum zzif.zza zzb;
    public static final enum zzif.zza zzc;
    public static final enum zzif.zza zzd;
    public final String zze;
    private static final zzif.zza[] zzf;

    static {
        zzif.zza.zza = new zzif.zza("AD_STORAGE", 0, "ad_storage");
        zzif.zza.zzb = new zzif.zza("ANALYTICS_STORAGE", 1, "analytics_storage");
        zzif.zza.zzc = new zzif.zza("AD_USER_DATA", 2, "ad_user_data");
        zzif.zza.zzd = new zzif.zza("AD_PERSONALIZATION", 3, "ad_personalization");
        zzif.zza.zzf = new zzif.zza[]{zzif.zza.zza, zzif.zza.zzb, zzif.zza.zzc, zzif.zza.zzd};
    }

    private zzif.zza(String s, int v, String s1) {
        super(s, v);
        this.zze = s1;
    }

    public static zzif.zza[] values() {
        return (zzif.zza[])zzif.zza.zzf.clone();
    }
}

