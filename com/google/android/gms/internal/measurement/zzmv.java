package com.google.android.gms.internal.measurement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public class zzmv extends Enum {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    final class zzmu extends zzmv {
        private zzmu(String s, int v, zznf zznf0, int v1) {
            super(s, 8, zznf0, 2, null);
        }

        public zzmu(String s, int v, zznf zznf0, int v1, k5 k50) {
            this(s, 8, zznf0, 2);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    final class zzmw extends zzmv {
        private zzmw(String s, int v, zznf zznf0, int v1) {
            super(s, 9, zznf0, 3, null);
        }

        public zzmw(String s, int v, zznf zznf0, int v1, l5 l50) {
            this(s, 9, zznf0, 3);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    final class zzmy extends zzmv {
        private zzmy(String s, int v, zznf zznf0, int v1) {
            super(s, 10, zznf0, 2, null);
        }

        public zzmy(String s, int v, zznf zznf0, int v1, n5 n50) {
            this(s, 10, zznf0, 2);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    final class zzna extends zzmv {
        private zzna(String s, int v, zznf zznf0, int v1) {
            super(s, 11, zznf0, 2, null);
        }

        public zzna(String s, int v, zznf zznf0, int v1, p5 p50) {
            this(s, 11, zznf0, 2);
        }
    }

    public static final enum zzmv zza;
    public static final enum zzmv zzb;
    public static final enum zzmv zzc;
    public static final enum zzmv zzd;
    public static final enum zzmv zze;
    public static final enum zzmv zzf;
    public static final enum zzmv zzg;
    public static final enum zzmv zzh;
    public static final enum zzmv zzi;
    public static final enum zzmv zzj;
    public static final enum zzmv zzk;
    public static final enum zzmv zzl;
    public static final enum zzmv zzm;
    public static final enum zzmv zzn;
    public static final enum zzmv zzo;
    public static final enum zzmv zzp;
    public static final enum zzmv zzq;
    public static final enum zzmv zzr;
    private static final zzmv[] zzs;
    private final zznf zzt;
    private final int zzu;

    static {
        zzmv.zza = new zzmv("DOUBLE", 0, zznf.zzd, 1);
        zzmv.zzb = new zzmv("FLOAT", 1, zznf.zzc, 5);
        zzmv.zzc = new zzmv("INT64", 2, zznf.zzb, 0);
        zzmv.zzd = new zzmv("UINT64", 3, zznf.zzb, 0);
        zzmv.zze = new zzmv("INT32", 4, zznf.zza, 0);
        zzmv.zzf = new zzmv("FIXED64", 5, zznf.zzb, 1);
        zzmv.zzg = new zzmv("FIXED32", 6, zznf.zza, 5);
        zzmv.zzh = new zzmv("BOOL", 7, zznf.zze, 0);
        zzmu zzmu0 = new zzmu("STRING", 8, zznf.zzf, 2, null);
        zzmv.zzi = zzmu0;
        zzmw zzmw0 = new zzmw("GROUP", 9, zznf.zzi, 3, null);
        zzmv.zzj = zzmw0;
        zzmy zzmy0 = new zzmy("MESSAGE", 10, zznf.zzi, 2, null);
        zzmv.zzk = zzmy0;
        zzna zzna0 = new zzna("BYTES", 11, zznf.zzg, 2, null);
        zzmv.zzl = zzna0;
        zzmv.zzm = new zzmv("UINT32", 12, zznf.zza, 0);
        zzmv.zzn = new zzmv("ENUM", 13, zznf.zzh, 0);
        zzmv.zzo = new zzmv("SFIXED32", 14, zznf.zza, 5);
        zzmv.zzp = new zzmv("SFIXED64", 15, zznf.zzb, 1);
        zzmv.zzq = new zzmv("SINT32", 16, zznf.zza, 0);
        zzmv.zzr = new zzmv("SINT64", 17, zznf.zzb, 0);
        zzmv.zzs = new zzmv[]{zzmv.zza, zzmv.zzb, zzmv.zzc, zzmv.zzd, zzmv.zze, zzmv.zzf, zzmv.zzg, zzmv.zzh, zzmu0, zzmw0, zzmy0, zzna0, zzmv.zzm, zzmv.zzn, zzmv.zzo, zzmv.zzp, zzmv.zzq, zzmv.zzr};
    }

    private zzmv(String s, int v, zznf zznf0, int v1) {
        super(s, v);
        this.zzt = zznf0;
        this.zzu = v1;
    }

    public zzmv(String s, int v, zznf zznf0, int v1, o5 o50) {
        this(s, v, zznf0, v1);
    }

    public static zzmv[] values() {
        return (zzmv[])zzmv.zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zznf zzb() {
        return this.zzt;
    }
}

