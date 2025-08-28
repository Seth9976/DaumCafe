package com.google.android.gms.internal.measurement;

import a6.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzfi.zzk.zza extends Enum implements V3 {
    private static final enum zzfi.zzk.zza zza;
    private static final enum zzfi.zzk.zza zzb;
    private static final U3 zzc;
    private static final zzfi.zzk.zza[] zzd;
    private final int zze;

    static {
        zzfi.zzk.zza.zza = new zzfi.zzk.zza("RADS", 0, 1);
        zzfi.zzk.zza.zzb = new zzfi.zzk.zza("PROVISIONING", 1, 2);
        zzfi.zzk.zza.zzd = new zzfi.zzk.zza[]{zzfi.zzk.zza.zza, zzfi.zzk.zza.zzb};
        zzfi.zzk.zza.zzc = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzfi.zzk.zza(String s, int v, int v1) {
        super(s, v);
        this.zze = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzfi.zzk.zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + this.name() + '>';
    }

    public static zzfi.zzk.zza[] values() {
        return (zzfi.zzk.zza[])zzfi.zzk.zza.zzd.clone();
    }

    public static zzfi.zzk.zza zza(int v) {
        switch(v) {
            case 1: {
                return zzfi.zzk.zza.zza;
            }
            case 2: {
                return zzfi.zzk.zza.zzb;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.V3
    public final int zza() {
        return this.zze;
    }

    public static X3 zzb() {
        return h2.a;
    }
}

