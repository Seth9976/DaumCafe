package com.google.android.gms.internal.measurement;

import com.bumptech.glide.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzfk extends Enum implements V3 {
    private static final enum zzfk zza;
    private static final enum zzfk zzb;
    private static final enum zzfk zzc;
    private static final enum zzfk zzd;
    private static final enum zzfk zze;
    private static final enum zzfk zzf;
    private static final U3 zzg;
    private static final zzfk[] zzh;
    private final int zzi;

    static {
        zzfk.zza = new zzfk("AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_UNKNOWN", 0, 0);
        zzfk.zzb = new zzfk("AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_RESTRICTED", 1, 1);
        zzfk.zzc = new zzfk("AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_DENIED", 2, 2);
        zzfk.zzd = new zzfk("AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_AUTHORIZED", 3, 3);
        zzfk.zze = new zzfk("AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_NOT_DETERMINED", 4, 4);
        zzfk.zzf = new zzfk("AT_TRACKING_MANAGER_AUTHORIZATION_STATUS_NOT_CONFIGURED", 5, 5);
        zzfk.zzh = new zzfk[]{zzfk.zza, zzfk.zzb, zzfk.zzc, zzfk.zzd, zzfk.zze, zzfk.zzf};
        zzfk.zzg = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzfk(String s, int v, int v1) {
        super(s, v);
        this.zzi = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzfk.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + this.name() + '>';
    }

    public static zzfk[] values() {
        return (zzfk[])zzfk.zzh.clone();
    }

    public static zzfk zza(int v) {
        switch(v) {
            case 0: {
                return zzfk.zza;
            }
            case 1: {
                return zzfk.zzb;
            }
            case 2: {
                return zzfk.zzc;
            }
            case 3: {
                return zzfk.zzd;
            }
            case 4: {
                return zzfk.zze;
            }
            case 5: {
                return zzfk.zzf;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.V3
    public final int zza() {
        return this.zzi;
    }

    public static X3 zzb() {
        return g2.a;
    }
}

