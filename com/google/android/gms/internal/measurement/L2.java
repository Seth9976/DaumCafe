package com.google.android.gms.internal.measurement;

import java.util.List;

public final class l2 extends Q3 implements t4 {
    private static final l2 zzc;
    private static volatile E4 zzd;
    private int zze;
    private Y3 zzf;
    private j2 zzg;

    static {
        l2 l20 = new l2();
        l2.zzc = l20;
        Q3.j(l2.class, l20);
    }

    public l2() {
        super();
        this.zzf = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(i2.a[v - 1]) {
            case 1: {
                return new l2();
            }
            case 2: {
                return new h1(15);
            }
            case 3: {
                return new G4(l2.zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001B\u0002ဉ\u0000", new Object[]{"zze", "zzf", m2.class, "zzg"});
            }
            case 4: {
                return l2.zzc;
            }
            case 5: {
                E4 e40 = l2.zzd;
                if(e40 == null) {
                    Class class0 = l2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = l2.zzd;
                        if(e40 == null) {
                            e40 = new L3(l2.zzc);
                            l2.zzd = e40;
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

    public static l2 o() {
        return l2.zzc;
    }

    public final j2 zza() {
        return this.zzg == null ? j2.zzc() : this.zzg;
    }

    public final List zzc() {
        return this.zzf;
    }
}

