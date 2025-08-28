package com.google.android.gms.internal.measurement;

public final class w1 extends Q3 implements t4 {
    private static final w1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        w1 w10 = new w1();
        w1.zzc = w10;
        Q3.j(w1.class, w10);
    }

    public w1() {
        super();
        this.zzf = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new w1();
            }
            case 2: {
                return new v1(w1.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(w1.zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            }
            case 4: {
                return w1.zzc;
            }
            case 5: {
                E4 e40 = w1.zzd;
                if(e40 == null) {
                    Class class0 = w1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = w1.zzd;
                        if(e40 == null) {
                            e40 = new L3(w1.zzc);
                            w1.zzd = e40;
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

    public static void o(w1 w10, String s) {
        w10.getClass();
        s.getClass();
        w10.zze |= 1;
        w10.zzf = s;
    }

    public final int zza() {
        return this.zzi;
    }

    public final String zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzg() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }
}

