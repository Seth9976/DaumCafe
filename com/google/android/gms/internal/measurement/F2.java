package com.google.android.gms.internal.measurement;

public final class f2 extends Q3 implements t4 {
    private static final f2 zzc;
    private static volatile E4 zzd;
    private int zze;
    private long zzf;
    private String zzg;
    private String zzh;
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        f2 f20 = new f2();
        f2.zzc = f20;
        Q3.j(f2.class, f20);
    }

    public f2() {
        super();
        this.zzg = "";
        this.zzh = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(F1.a[v - 1]) {
            case 1: {
                return new f2();
            }
            case 2: {
                return new e2(f2.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(f2.zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            }
            case 4: {
                return f2.zzc;
            }
            case 5: {
                E4 e40 = f2.zzd;
                if(e40 == null) {
                    Class class0 = f2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = f2.zzd;
                        if(e40 == null) {
                            e40 = new L3(f2.zzc);
                            f2.zzd = e40;
                        }
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(class0);
                        throw throwable0;
                    }
                    __monitor_exit(class0);
                }
                return e40;
            }
            case 6: {
                return (byte)1;
            }
            case 7: {
                return null;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    public static void o(f2 f20, double f) {
        f20.zze |= 0x20;
        f20.zzk = f;
    }

    public static void p(f2 f20, long v) {
        f20.zze |= 1;
        f20.zzf = v;
    }

    public static void q(f2 f20, String s) {
        f20.getClass();
        s.getClass();
        f20.zze |= 2;
        f20.zzg = s;
    }

    public static void r(f2 f20) {
        f20.zze &= -5;
        f20.zzh = f2.zzc.zzh;
    }

    public static void s(f2 f20) {
        f20.zze &= -9;
        f20.zzi = 0L;
    }

    public static void t(f2 f20, long v) {
        f20.zze |= 8;
        f20.zzi = v;
    }

    public static void u(f2 f20, String s) {
        f20.getClass();
        s.getClass();
        f20.zze |= 4;
        f20.zzh = s;
    }

    public static void v(f2 f20) {
        f20.zze &= -33;
        f20.zzk = 0.0;
    }

    public final double zza() {
        return this.zzk;
    }

    public final float zzb() {
        return this.zzj;
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzf;
    }

    public static e2 zze() {
        return (e2)f2.zzc.l();
    }

    public final String zzg() {
        return this.zzg;
    }

    public final String zzh() {
        return this.zzh;
    }

    public final boolean zzi() {
        return (this.zze & 0x20) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 4) != 0;
    }
}

