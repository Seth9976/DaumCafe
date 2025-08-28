package com.google.android.gms.measurement.internal;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class zzak extends Enum {
    public static final enum zzak zza;
    public static final enum zzak zzb;
    public static final enum zzak zzc;
    public static final enum zzak zzd;
    public static final enum zzak zze;
    public static final enum zzak zzf;
    public static final enum zzak zzg;
    public static final enum zzak zzh;
    public static final enum zzak zzi;
    private static final zzak[] zzj;
    private final char zzk;

    static {
        zzak.zza = new zzak("UNSET", 0, '0');
        zzak.zzb = new zzak("REMOTE_DEFAULT", 1, '1');
        zzak.zzc = new zzak("REMOTE_DELEGATION", 2, '2');
        zzak.zzd = new zzak("MANIFEST", 3, '3');
        zzak.zze = new zzak("INITIALIZATION", 4, '4');
        zzak.zzf = new zzak("API", 5, '5');
        zzak.zzg = new zzak("CHILD_ACCOUNT", 6, '6');
        zzak.zzh = new zzak("TCF", 7, '7');
        zzak.zzi = new zzak("FAILSAFE", 8, '9');
        zzak.zzj = new zzak[]{zzak.zza, zzak.zzb, zzak.zzc, zzak.zzd, zzak.zze, zzak.zzf, zzak.zzg, zzak.zzh, zzak.zzi};
    }

    private zzak(String s, int v, char c) {
        super(s, v);
        this.zzk = c;
    }

    public static zzak[] values() {
        return (zzak[])zzak.zzj.clone();
    }

    public static char zza(zzak zzak0) {
        return zzak0.zzk;
    }

    public static zzak zza(char c) {
        zzak[] arr_zzak = zzak.values();
        for(int v = 0; v < arr_zzak.length; ++v) {
            zzak zzak0 = arr_zzak[v];
            if(zzak0.zzk == c) {
                return zzak0;
            }
        }
        return zzak.zza;
    }
}

