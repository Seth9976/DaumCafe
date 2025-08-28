package com.google.android.gms.internal.measurement;

import java.util.List;

public final class t1 extends Q3 implements t4 {
    private static final t1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private Y3 zzf;
    private Y3 zzg;
    private Y3 zzh;
    private boolean zzi;
    private Y3 zzj;

    static {
        t1 t10 = new t1();
        t1.zzc = t10;
        Q3.j(t1.class, t10);
    }

    public t1() {
        super();
        this.zzf = H4.zzd();
        this.zzg = H4.zzd();
        this.zzh = H4.zzd();
        this.zzj = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new t1();
            }
            case 2: {
                return new h1(2);
            }
            case 3: {
                return new G4(t1.zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001B\u0002\u001B\u0003\u001B\u0004ဇ\u0000\u0005\u001B", new Object[]{"zze", "zzf", q1.class, "zzg", r1.class, "zzh", s1.class, "zzi", "zzj", q1.class});
            }
            case 4: {
                return t1.zzc;
            }
            case 5: {
                E4 e40 = t1.zzd;
                if(e40 == null) {
                    Class class0 = t1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = t1.zzd;
                        if(e40 == null) {
                            e40 = new L3(t1.zzc);
                            t1.zzd = e40;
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

    public static t1 o() {
        return t1.zzc;
    }

    public static t1 zzb() {
        return t1.zzc;
    }

    public final List zzc() {
        return this.zzh;
    }

    public final List zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }
}

