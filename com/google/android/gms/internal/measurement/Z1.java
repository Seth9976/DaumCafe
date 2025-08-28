package com.google.android.gms.internal.measurement;

public final class z1 extends Q3 implements t4 {
    private static final z1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        z1 z10 = new z1();
        z1.zzc = z10;
        Q3.j(z1.class, z10);
    }

    public z1() {
        super();
        this.zzf = 14;
        this.zzg = 11;
        this.zzh = 60;
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new z1();
            }
            case 2: {
                return new h1(7);
            }
            case 3: {
                return new G4(z1.zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            }
            case 4: {
                return z1.zzc;
            }
            case 5: {
                E4 e40 = z1.zzd;
                if(e40 == null) {
                    Class class0 = z1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = z1.zzd;
                        if(e40 == null) {
                            e40 = new L3(z1.zzc);
                            z1.zzd = e40;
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

    public static z1 o() {
        return z1.zzc;
    }
}

