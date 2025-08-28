package com.google.android.gms.internal.measurement;

public final class s1 extends Q3 implements t4 {
    private static final s1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private String zzf;
    private String zzg;

    static {
        s1 s10 = new s1();
        s1.zzc = s10;
        Q3.j(s1.class, s10);
    }

    public s1() {
        super();
        this.zzf = "";
        this.zzg = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new s1();
            }
            case 2: {
                return new h1(5);
            }
            case 3: {
                return new G4(s1.zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
            }
            case 4: {
                return s1.zzc;
            }
            case 5: {
                E4 e40 = s1.zzd;
                if(e40 == null) {
                    Class class0 = s1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = s1.zzd;
                        if(e40 == null) {
                            e40 = new L3(s1.zzc);
                            s1.zzd = e40;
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

    public static s1 o() {
        return s1.zzc;
    }

    public final String zzb() {
        return this.zzf;
    }
}

