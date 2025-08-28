package com.google.android.gms.internal.measurement;

import com.bumptech.glide.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzfp.zzd.zzb extends Enum implements V3 {
    public static final enum zzfp.zzd.zzb zza;
    public static final enum zzfp.zzd.zzb zzb;
    public static final enum zzfp.zzd.zzb zzc;
    public static final enum zzfp.zzd.zzb zzd;
    public static final enum zzfp.zzd.zzb zze;
    private static final U3 zzf;
    private static final zzfp.zzd.zzb[] zzg;
    private final int zzh;

    static {
        zzfp.zzd.zzb.zza = new zzfp.zzd.zzb("UNKNOWN", 0, 0);
        zzfp.zzd.zzb.zzb = new zzfp.zzd.zzb("STRING", 1, 1);
        zzfp.zzd.zzb.zzc = new zzfp.zzd.zzb("NUMBER", 2, 2);
        zzfp.zzd.zzb.zzd = new zzfp.zzd.zzb("BOOLEAN", 3, 3);
        zzfp.zzd.zzb.zze = new zzfp.zzd.zzb("STATEMENT", 4, 4);
        zzfp.zzd.zzb.zzg = new zzfp.zzd.zzb[]{zzfp.zzd.zzb.zza, zzfp.zzd.zzb.zzb, zzfp.zzd.zzb.zzc, zzfp.zzd.zzb.zzd, zzfp.zzd.zzb.zze};
        zzfp.zzd.zzb.zzf = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzfp.zzd.zzb(String s, int v, int v1) {
        super(s, v);
        this.zzh = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzfp.zzd.zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + this.name() + '>';
    }

    public static zzfp.zzd.zzb[] values() {
        return (zzfp.zzd.zzb[])zzfp.zzd.zzb.zzg.clone();
    }

    public static zzfp.zzd.zzb zza(int v) {
        switch(v) {
            case 0: {
                return zzfp.zzd.zzb.zza;
            }
            case 1: {
                return zzfp.zzd.zzb.zzb;
            }
            case 2: {
                return zzfp.zzd.zzb.zzc;
            }
            case 3: {
                return zzfp.zzd.zzb.zzd;
            }
            case 4: {
                return zzfp.zzd.zzb.zze;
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
        return o2.a;
    }
}

