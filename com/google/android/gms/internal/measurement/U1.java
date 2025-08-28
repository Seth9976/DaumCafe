package com.google.android.gms.internal.measurement;

public final class u1 extends Q3 implements t4 {
    private static final u1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private String zzf;
    private Y3 zzg;
    private boolean zzh;

    static {
        u1 u10 = new u1();
        u1.zzc = u10;
        Q3.j(u1.class, u10);
    }

    public u1() {
        super();
        this.zzf = "";
        this.zzg = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new u1();
            }
            case 2: {
                return new h1(6);
            }
            case 3: {
                return new G4(u1.zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001B\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", A1.class, "zzh"});
            }
            case 4: {
                return u1.zzc;
            }
            case 5: {
                E4 e40 = u1.zzd;
                if(e40 == null) {
                    Class class0 = u1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = u1.zzd;
                        if(e40 == null) {
                            e40 = new L3(u1.zzc);
                            u1.zzd = e40;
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

    public static u1 o() {
        return u1.zzc;
    }

    public final String zzb() {
        return this.zzf;
    }
}

