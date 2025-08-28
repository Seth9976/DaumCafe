package com.google.android.gms.internal.measurement;

import a6.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzew.zzf.zza extends Enum implements V3 {
    public static final enum zzew.zzf.zza zza;
    public static final enum zzew.zzf.zza zzb;
    public static final enum zzew.zzf.zza zzc;
    public static final enum zzew.zzf.zza zzd;
    public static final enum zzew.zzf.zza zze;
    public static final enum zzew.zzf.zza zzf;
    public static final enum zzew.zzf.zza zzg;
    private static final U3 zzh;
    private static final zzew.zzf.zza[] zzi;
    private final int zzj;

    static {
        zzew.zzf.zza.zza = new zzew.zzf.zza("UNKNOWN_MATCH_TYPE", 0, 0);
        zzew.zzf.zza.zzb = new zzew.zzf.zza("REGEXP", 1, 1);
        zzew.zzf.zza.zzc = new zzew.zzf.zza("BEGINS_WITH", 2, 2);
        zzew.zzf.zza.zzd = new zzew.zzf.zza("ENDS_WITH", 3, 3);
        zzew.zzf.zza.zze = new zzew.zzf.zza("PARTIAL", 4, 4);
        zzew.zzf.zza.zzf = new zzew.zzf.zza("EXACT", 5, 5);
        zzew.zzf.zza.zzg = new zzew.zzf.zza("IN_LIST", 6, 6);
        zzew.zzf.zza.zzi = new zzew.zzf.zza[]{zzew.zzf.zza.zza, zzew.zzf.zza.zzb, zzew.zzf.zza.zzc, zzew.zzf.zza.zzd, zzew.zzf.zza.zze, zzew.zzf.zza.zzf, zzew.zzf.zza.zzg};
        zzew.zzf.zza.zzh = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private zzew.zzf.zza(String s, int v, int v1) {
        super(s, v);
        this.zzj = v1;
    }

    @Override
    public final String toString() {
        return "<" + zzew.zzf.zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzj + " name=" + this.name() + '>';
    }

    public static zzew.zzf.zza[] values() {
        return (zzew.zzf.zza[])zzew.zzf.zza.zzi.clone();
    }

    public static zzew.zzf.zza zza(int v) {
        switch(v) {
            case 0: {
                return zzew.zzf.zza.zza;
            }
            case 1: {
                return zzew.zzf.zza.zzb;
            }
            case 2: {
                return zzew.zzf.zza.zzc;
            }
            case 3: {
                return zzew.zzf.zza.zzd;
            }
            case 4: {
                return zzew.zzf.zza.zze;
            }
            case 5: {
                return zzew.zzf.zza.zzf;
            }
            case 6: {
                return zzew.zzf.zza.zzg;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.V3
    public final int zza() {
        return this.zzj;
    }

    public static X3 zzb() {
        return n1.a;
    }
}

