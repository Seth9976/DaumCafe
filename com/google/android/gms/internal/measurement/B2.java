package com.google.android.gms.internal.measurement;

import java.util.List;

public final class b2 extends Q3 implements t4 {
    private static final b2 zzc;
    private static volatile E4 zzd;
    private Z3 zze;
    private Z3 zzf;
    private Y3 zzg;
    private Y3 zzh;

    static {
        b2 b20 = new b2();
        b2.zzc = b20;
        Q3.j(b2.class, b20);
    }

    public b2() {
        super();
        this.zze = i4.zzd();
        this.zzf = i4.zzd();
        this.zzg = H4.zzd();
        this.zzh = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(F1.a[v - 1]) {
            case 1: {
                return new b2();
            }
            case 2: {
                return new a2(b2.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(b2.zzc, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001B\u0004\u001B", new Object[]{"zze", "zzf", "zzg", M1.class, "zzh", d2.class});
            }
            case 4: {
                return b2.zzc;
            }
            case 5: {
                E4 e40 = b2.zzd;
                if(e40 == null) {
                    Class class0 = b2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = b2.zzd;
                        if(e40 == null) {
                            e40 = new L3(b2.zzc);
                            b2.zzd = e40;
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

    public static void o(b2 b20, Iterable iterable0) {
        Z3 z30 = b20.zze;
        if(!((f3)z30).zzc()) {
            b20.zze = Q3.g(z30);
        }
        c3.b(b20.zze, iterable0);
    }

    public static void p(b2 b20) {
        b20.getClass();
        b20.zze = i4.zzd();
    }

    public static void q(b2 b20, Iterable iterable0) {
        Z3 z30 = b20.zzf;
        if(!((f3)z30).zzc()) {
            b20.zzf = Q3.g(z30);
        }
        c3.b(b20.zzf, iterable0);
    }

    public static void r(b2 b20) {
        b20.getClass();
        b20.zzf = i4.zzd();
    }

    public static void s(b2 b20) {
        b20.getClass();
        b20.zzg = H4.zzd();
    }

    public static void t(b2 b20, Iterable iterable0) {
        Y3 y30 = b20.zzg;
        if(!y30.zzc()) {
            b20.zzg = Q3.f(y30);
        }
        c3.b(b20.zzg, iterable0);
    }

    public static void u(b2 b20) {
        b20.getClass();
        b20.zzh = H4.zzd();
    }

    public static void v(b2 b20, Iterable iterable0) {
        Y3 y30 = b20.zzh;
        if(!y30.zzc()) {
            b20.zzh = Q3.f(y30);
        }
        c3.b(b20.zzh, iterable0);
    }

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf.size();
    }

    public final int zzc() {
        return this.zzh.size();
    }

    public final int zzd() {
        return this.zze.size();
    }

    public static a2 zze() {
        return (a2)b2.zzc.l();
    }

    public static b2 zzg() {
        return b2.zzc;
    }

    public final List zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zzf;
    }

    public final List zzj() {
        return this.zzh;
    }

    public final List zzk() {
        return this.zze;
    }
}

