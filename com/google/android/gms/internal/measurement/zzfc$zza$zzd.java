package com.google.android.gms.internal.measurement;

import com.bumptech.glide.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzfc.zza.zzd extends Enum implements V3 {
    public static final enum zzfc.zza.zzd zza;
    public static final enum zzfc.zza.zzd zzb;
    private static final enum zzfc.zza.zzd zzc;
    private static final U3 zzd;
    private static final zzfc.zza.zzd[] zze;
    private final int zzf;

    static {
        zzfc.zza.zzd.zza = new zzfc.zza.zzd("CONSENT_STATUS_UNSPECIFIED", 0, 0);
        zzfc.zza.zzd.zzb = new zzfc.zza.zzd("GRANTED", 1, 1);
        zzfc.zza.zzd.zzc = new zzfc.zza.zzd("DENIED", 2, 2);
        zzfc.zza.zzd.zze = new zzfc.zza.zzd[]{zzfc.zza.zzd.zza, zzfc.zza.zzd.zzb, zzfc.zza.zzd.zzc};
        zzfc.zza.zzd.zzd = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzfc.zza.zzd(String s, int v, int v1) {
        super(s, v);
        this.zzf = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzfc.zza.zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + this.name() + '>';
    }

    public static zzfc.zza.zzd[] values() {
        return (zzfc.zza.zzd[])zzfc.zza.zzd.zze.clone();
    }

    public static zzfc.zza.zzd zza(int v) {
        switch(v) {
            case 0: {
                return zzfc.zza.zzd.zza;
            }
            case 1: {
                return zzfc.zza.zzd.zzb;
            }
            case 2: {
                return zzfc.zza.zzd.zzc;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.V3
    public final int zza() {
        return this.zzf;
    }

    public static X3 zzb() {
        return D1.a;
    }
}

