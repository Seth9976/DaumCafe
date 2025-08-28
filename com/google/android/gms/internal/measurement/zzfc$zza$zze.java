package com.google.android.gms.internal.measurement;

import a6.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzfc.zza.zze extends Enum implements V3 {
    public static final enum zzfc.zza.zze zza;
    public static final enum zzfc.zza.zze zzb;
    public static final enum zzfc.zza.zze zzc;
    public static final enum zzfc.zza.zze zzd;
    public static final enum zzfc.zza.zze zze;
    private static final U3 zzf;
    private static final zzfc.zza.zze[] zzg;
    private final int zzh;

    static {
        zzfc.zza.zze.zza = new zzfc.zza.zze("CONSENT_TYPE_UNSPECIFIED", 0, 0);
        zzfc.zza.zze.zzb = new zzfc.zza.zze("AD_STORAGE", 1, 1);
        zzfc.zza.zze.zzc = new zzfc.zza.zze("ANALYTICS_STORAGE", 2, 2);
        zzfc.zza.zze.zzd = new zzfc.zza.zze("AD_USER_DATA", 3, 3);
        zzfc.zza.zze.zze = new zzfc.zza.zze("AD_PERSONALIZATION", 4, 4);
        zzfc.zza.zze.zzg = new zzfc.zza.zze[]{zzfc.zza.zze.zza, zzfc.zza.zze.zzb, zzfc.zza.zze.zzc, zzfc.zza.zze.zzd, zzfc.zza.zze.zze};
        zzfc.zza.zze.zzf = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzfc.zza.zze(String s, int v, int v1) {
        super(s, v);
        this.zzh = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzfc.zza.zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + this.name() + '>';
    }

    public static zzfc.zza.zze[] values() {
        return (zzfc.zza.zze[])zzfc.zza.zze.zzg.clone();
    }

    public static zzfc.zza.zze zza(int v) {
        switch(v) {
            case 0: {
                return zzfc.zza.zze.zza;
            }
            case 1: {
                return zzfc.zza.zze.zzb;
            }
            case 2: {
                return zzfc.zza.zze.zzc;
            }
            case 3: {
                return zzfc.zza.zze.zzd;
            }
            case 4: {
                return zzfc.zza.zze.zze;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.V3
    public final int zza() {
        return this.zzh;
    }

    public static X3 zzb() {
        return E1.a;
    }
}

