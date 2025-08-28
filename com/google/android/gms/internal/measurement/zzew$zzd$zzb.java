package com.google.android.gms.internal.measurement;

import com.bumptech.glide.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzew.zzd.zzb extends Enum implements V3 {
    public static final enum zzew.zzd.zzb zza;
    public static final enum zzew.zzd.zzb zzb;
    public static final enum zzew.zzd.zzb zzc;
    public static final enum zzew.zzd.zzb zzd;
    public static final enum zzew.zzd.zzb zze;
    private static final U3 zzf;
    private static final zzew.zzd.zzb[] zzg;
    private final int zzh;

    static {
        zzew.zzd.zzb.zza = new zzew.zzd.zzb("UNKNOWN_COMPARISON_TYPE", 0, 0);
        zzew.zzd.zzb.zzb = new zzew.zzd.zzb("LESS_THAN", 1, 1);
        zzew.zzd.zzb.zzc = new zzew.zzd.zzb("GREATER_THAN", 2, 2);
        zzew.zzd.zzb.zzd = new zzew.zzd.zzb("EQUAL", 3, 3);
        zzew.zzd.zzb.zze = new zzew.zzd.zzb("BETWEEN", 4, 4);
        zzew.zzd.zzb.zzg = new zzew.zzd.zzb[]{zzew.zzd.zzb.zza, zzew.zzd.zzb.zzb, zzew.zzd.zzb.zzc, zzew.zzd.zzb.zzd, zzew.zzd.zzb.zze};
        zzew.zzd.zzb.zzf = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzew.zzd.zzb(String s, int v, int v1) {
        super(s, v);
        this.zzh = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzew.zzd.zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + this.name() + '>';
    }

    public static zzew.zzd.zzb[] values() {
        return (zzew.zzd.zzb[])zzew.zzd.zzb.zzg.clone();
    }

    public static zzew.zzd.zzb zza(int v) {
        switch(v) {
            case 0: {
                return zzew.zzd.zzb.zza;
            }
            case 1: {
                return zzew.zzd.zzb.zzb;
            }
            case 2: {
                return zzew.zzd.zzb.zzc;
            }
            case 3: {
                return zzew.zzd.zzb.zzd;
            }
            case 4: {
                return zzew.zzd.zzb.zze;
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
        return m1.a;
    }
}

