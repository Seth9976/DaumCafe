package com.google.android.gms.internal.measurement;

import java.util.List;

public final class k2 extends Q3 implements t4 {
    private static final k2 zzc;
    private static volatile E4 zzd;
    private int zze;
    private String zzf;
    private Y3 zzg;

    static {
        k2 k20 = new k2();
        k2.zzc = k20;
        Q3.j(k2.class, k20);
    }

    public k2() {
        super();
        this.zzf = "";
        this.zzg = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(i2.a[v - 1]) {
            case 1: {
                return new k2();
            }
            case 2: {
                return new h1(14);
            }
            case 3: {
                return new G4(k2.zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001B", new Object[]{"zze", "zzf", "zzg", m2.class});
            }
            case 4: {
                return k2.zzc;
            }
            case 5: {
                E4 e40 = k2.zzd;
                if(e40 == null) {
                    Class class0 = k2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = k2.zzd;
                        if(e40 == null) {
                            e40 = new L3(k2.zzc);
                            k2.zzd = e40;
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

    public static k2 o() {
        return k2.zzc;
    }

    public final String zzb() {
        return this.zzf;
    }

    public final List zzc() {
        return this.zzg;
    }
}

