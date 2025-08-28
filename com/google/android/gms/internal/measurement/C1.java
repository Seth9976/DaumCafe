package com.google.android.gms.internal.measurement;

import java.util.List;

public final class c1 extends Q3 implements t4 {
    private static final c1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private Y3 zzg;
    private Y3 zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        c1 c10 = new c1();
        c1.zzc = c10;
        Q3.j(c1.class, c10);
    }

    public c1() {
        super();
        this.zzg = H4.zzd();
        this.zzh = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(a1.a[v - 1]) {
            case 1: {
                return new c1();
            }
            case 2: {
                return new b1(c1.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(c1.zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001B\u0003\u001B\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", k1.class, "zzh", e1.class, "zzi", "zzj"});
            }
            case 4: {
                return c1.zzc;
            }
            case 5: {
                E4 e40 = c1.zzd;
                if(e40 == null) {
                    Class class0 = c1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = c1.zzd;
                        if(e40 == null) {
                            e40 = new L3(c1.zzc);
                            c1.zzd = e40;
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

    public static void o(c1 c10, int v, e1 e10) {
        c10.getClass();
        e10.getClass();
        Y3 y30 = c10.zzh;
        if(!y30.zzc()) {
            c10.zzh = Q3.f(y30);
        }
        c10.zzh.set(v, e10);
    }

    public static void p(c1 c10, int v, k1 k10) {
        c10.getClass();
        k10.getClass();
        Y3 y30 = c10.zzg;
        if(!y30.zzc()) {
            c10.zzg = Q3.f(y30);
        }
        c10.zzg.set(v, k10);
    }

    public final int zza() {
        return this.zzf;
    }

    public final e1 zza(int v) {
        return (e1)this.zzh.get(v);
    }

    public final int zzb() {
        return this.zzh.size();
    }

    public final k1 zzb(int v) {
        return (k1)this.zzg.get(v);
    }

    public final int zzc() {
        return this.zzg.size();
    }

    public final List zze() {
        return this.zzh;
    }

    public final List zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }
}

