package com.google.android.gms.internal.measurement;

public final class k1 extends Q3 implements t4 {
    private static final k1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private String zzg;
    private g1 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        k1 k10 = new k1();
        k1.zzc = k10;
        Q3.j(k1.class, k10);
    }

    public k1() {
        super();
        this.zzg = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(a1.a[v - 1]) {
            case 1: {
                return new k1();
            }
            case 2: {
                return new j1(k1.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(k1.zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            }
            case 4: {
                return k1.zzc;
            }
            case 5: {
                E4 e40 = k1.zzd;
                if(e40 == null) {
                    Class class0 = k1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = k1.zzd;
                        if(e40 == null) {
                            e40 = new L3(k1.zzc);
                            k1.zzd = e40;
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

    public static void o(k1 k10, String s) {
        k10.getClass();
        s.getClass();
        k10.zze |= 2;
        k10.zzg = s;
    }

    public final int zza() {
        return this.zzf;
    }

    public final g1 zzb() {
        return this.zzh == null ? g1.zzb() : this.zzh;
    }

    public static j1 zzc() {
        return (j1)k1.zzc.l();
    }

    public final String zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 0x20) != 0;
    }
}

