package com.google.android.gms.internal.measurement;

import java.util.List;

public final class d2 extends Q3 implements t4 {
    private static final d2 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private Z3 zzg;

    static {
        d2 d20 = new d2();
        d2.zzc = d20;
        Q3.j(d2.class, d20);
    }

    public d2() {
        super();
        this.zzg = i4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(F1.a[v - 1]) {
            case 1: {
                return new d2();
            }
            case 2: {
                return new c2(d2.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(d2.zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            }
            case 4: {
                return d2.zzc;
            }
            case 5: {
                E4 e40 = d2.zzd;
                if(e40 == null) {
                    Class class0 = d2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = d2.zzd;
                        if(e40 == null) {
                            e40 = new L3(d2.zzc);
                            d2.zzd = e40;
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

    public static void o(d2 d20, int v) {
        d20.zze |= 1;
        d20.zzf = v;
    }

    public static void p(d2 d20, Iterable iterable0) {
        Z3 z30 = d20.zzg;
        if(!((f3)z30).zzc()) {
            d20.zzg = Q3.g(z30);
        }
        c3.b(d20.zzg, iterable0);
    }

    public final int zza() {
        return this.zzg.size();
    }

    public final long zza(int v) {
        return ((i4)this.zzg).zzb(v);
    }

    public final int zzb() {
        return this.zzf;
    }

    public static c2 zzc() {
        return (c2)d2.zzc.l();
    }

    public final List zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }
}

