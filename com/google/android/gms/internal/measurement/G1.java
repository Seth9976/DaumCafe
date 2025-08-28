package com.google.android.gms.internal.measurement;

public final class g1 extends Q3 implements t4 {
    private static final g1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private l1 zzf;
    private i1 zzg;
    private boolean zzh;
    private String zzi;

    static {
        g1 g10 = new g1();
        g1.zzc = g10;
        Q3.j(g1.class, g10);
    }

    public g1() {
        super();
        this.zzi = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(a1.a[v - 1]) {
            case 1: {
                return new g1();
            }
            case 2: {
                return new f1(g1.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(g1.zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            }
            case 4: {
                return g1.zzc;
            }
            case 5: {
                E4 e40 = g1.zzd;
                if(e40 == null) {
                    Class class0 = g1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = g1.zzd;
                        if(e40 == null) {
                            e40 = new L3(g1.zzc);
                            g1.zzd = e40;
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

    public static void p(g1 g10, String s) {
        g10.getClass();
        s.getClass();
        g10.zze |= 8;
        g10.zzi = s;
    }

    public static g1 zzb() {
        return g1.zzc;
    }

    public final i1 zzc() {
        return this.zzg == null ? i1.zzc() : this.zzg;
    }

    public final l1 zzd() {
        return this.zzf == null ? l1.zzd() : this.zzf;
    }

    public final String zze() {
        return this.zzi;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 1) != 0;
    }
}

