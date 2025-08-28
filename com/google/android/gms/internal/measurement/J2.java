package com.google.android.gms.internal.measurement;

import java.util.List;

public final class j2 extends Q3 implements t4 {
    private static final j2 zzc;
    private static volatile E4 zzd;
    private Y3 zze;

    static {
        j2 j20 = new j2();
        j2.zzc = j20;
        Q3.j(j2.class, j20);
    }

    public j2() {
        super();
        this.zze = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(i2.a[v - 1]) {
            case 1: {
                return new j2();
            }
            case 2: {
                return new h1(13);
            }
            case 3: {
                return new G4(j2.zzc, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001B", new Object[]{"zze", k2.class});
            }
            case 4: {
                return j2.zzc;
            }
            case 5: {
                E4 e40 = j2.zzd;
                if(e40 == null) {
                    Class class0 = j2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = j2.zzd;
                        if(e40 == null) {
                            e40 = new L3(j2.zzc);
                            j2.zzd = e40;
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

    public static j2 o() {
        return j2.zzc;
    }

    public final int zza() {
        return this.zze.size();
    }

    public static j2 zzc() {
        return j2.zzc;
    }

    public final List zzd() {
        return this.zze;
    }
}

