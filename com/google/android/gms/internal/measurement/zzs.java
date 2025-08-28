package com.google.android.gms.internal.measurement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class zzs extends Enum {
    public static final enum zzs zza;
    public static final enum zzs zzb;
    public static final enum zzs zzc;
    public static final enum zzs zzd;
    public static final enum zzs zze;
    private static final zzs[] zzf;
    private final int zzg;

    static {
        zzs.zza = new zzs("DEBUG", 0, 3);
        zzs.zzb = new zzs("ERROR", 1, 6);
        zzs.zzc = new zzs("INFO", 2, 4);
        zzs.zzd = new zzs("VERBOSE", 3, 2);
        zzs.zze = new zzs("WARN", 4, 5);
        zzs.zzf = new zzs[]{zzs.zza, zzs.zzb, zzs.zzc, zzs.zzd, zzs.zze};
    }

    private zzs(String s, int v, int v1) {
        super(s, v);
        this.zzg = v1;
    }

    public static zzs[] values() {
        return (zzs[])zzs.zzf.clone();
    }

    public static zzs zza(int v) {
        switch(v) {
            case 2: {
                return zzs.zzd;
            }
            case 3: {
                return zzs.zza;
            }
            case 5: {
                return zzs.zze;
            }
            case 6: {
                return zzs.zzb;
            }
            default: {
                return zzs.zzc;
            }
        }
    }
}

