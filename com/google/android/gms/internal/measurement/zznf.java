package com.google.android.gms.internal.measurement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zznf extends Enum {
    public static final enum zznf zza;
    public static final enum zznf zzb;
    public static final enum zznf zzc;
    public static final enum zznf zzd;
    public static final enum zznf zze;
    public static final enum zznf zzf;
    public static final enum zznf zzg;
    public static final enum zznf zzh;
    public static final enum zznf zzi;
    private static final zznf[] zzj;
    private final Object zzk;

    static {
        zznf.zza = new zznf("INT", 0, 0);
        zznf.zzb = new zznf("LONG", 1, 0L);
        zznf.zzc = new zznf("FLOAT", 2, 0.0f);
        zznf.zzd = new zznf("DOUBLE", 3, 0.0);
        zznf.zze = new zznf("BOOLEAN", 4, Boolean.FALSE);
        zznf.zzf = new zznf("STRING", 5, "");
        zznf.zzg = new zznf("BYTE_STRING", 6, zzhu.zza);
        zznf.zzh = new zznf("ENUM", 7, null);
        zznf.zzi = new zznf("MESSAGE", 8, null);
        zznf.zzj = new zznf[]{zznf.zza, zznf.zzb, zznf.zzc, zznf.zzd, zznf.zze, zznf.zzf, zznf.zzg, zznf.zzh, zznf.zzi};
    }

    private zznf(String s, int v, Object object0) {
        super(s, v);
        this.zzk = object0;
    }

    public static zznf[] values() {
        return (zznf[])zznf.zzj.clone();
    }
}

