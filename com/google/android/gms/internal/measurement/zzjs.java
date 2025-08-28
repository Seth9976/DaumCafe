package com.google.android.gms.internal.measurement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzjs extends Enum {
    public static final enum zzjs zza;
    public static final enum zzjs zzb;
    public static final enum zzjs zzc;
    public static final enum zzjs zzd;
    public static final enum zzjs zze;
    public static final enum zzjs zzf;
    public static final enum zzjs zzg;
    public static final enum zzjs zzh;
    public static final enum zzjs zzi;
    public static final enum zzjs zzj;
    private static final zzjs[] zzk;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        zzjs.zza = new zzjs("VOID", 0, Void.class, Void.class, null);
        Class class0 = Integer.TYPE;
        zzjs.zzb = new zzjs("INT", 1, class0, Integer.class, 0);
        zzjs.zzc = new zzjs("LONG", 2, Long.TYPE, Long.class, 0L);
        zzjs.zzd = new zzjs("FLOAT", 3, Float.TYPE, Float.class, 0.0f);
        zzjs.zze = new zzjs("DOUBLE", 4, Double.TYPE, Double.class, 0.0);
        zzjs.zzf = new zzjs("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzjs.zzg = new zzjs("STRING", 6, String.class, String.class, "");
        zzjs.zzh = new zzjs("BYTE_STRING", 7, zzhu.class, zzhu.class, zzhu.zza);
        zzjs.zzi = new zzjs("ENUM", 8, class0, Integer.class, null);
        zzjs.zzj = new zzjs("MESSAGE", 9, Object.class, Object.class, null);
        zzjs.zzk = new zzjs[]{zzjs.zza, zzjs.zzb, zzjs.zzc, zzjs.zzd, zzjs.zze, zzjs.zzf, zzjs.zzg, zzjs.zzh, zzjs.zzi, zzjs.zzj};
    }

    private zzjs(String s, int v, Class class0, Class class1, Object object0) {
        super(s, v);
        this.zzl = class0;
        this.zzm = class1;
        this.zzn = object0;
    }

    public static zzjs[] values() {
        return (zzjs[])zzjs.zzk.clone();
    }

    public final Class zza() {
        return this.zzm;
    }
}

