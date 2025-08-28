package com.google.android.gms.internal.measurement;

import java.util.List;

public final class e1 extends Q3 implements t4 {
    private static final e1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private String zzg;
    private Y3 zzh;
    private boolean zzi;
    private i1 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        e1 e10 = new e1();
        e1.zzc = e10;
        Q3.j(e1.class, e10);
    }

    public e1() {
        super();
        this.zzg = "";
        this.zzh = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(a1.a[v - 1]) {
            case 1: {
                return new e1();
            }
            case 2: {
                return new d1(e1.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(e1.zzc, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001B\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", g1.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            }
            case 4: {
                return e1.zzc;
            }
            case 5: {
                E4 e40 = e1.zzd;
                if(e40 == null) {
                    Class class0 = e1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = e1.zzd;
                        if(e40 == null) {
                            e40 = new L3(e1.zzc);
                            e1.zzd = e40;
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

    public static void o(e1 e10, int v, g1 g10) {
        e10.getClass();
        g10.getClass();
        Y3 y30 = e10.zzh;
        if(!y30.zzc()) {
            e10.zzh = Q3.f(y30);
        }
        e10.zzh.set(v, g10);
    }

    public static void p(e1 e10, String s) {
        e10.getClass();
        s.getClass();
        e10.zze |= 2;
        e10.zzg = s;
    }

    public final int zza() {
        return this.zzh.size();
    }

    public final g1 zza(int v) {
        return (g1)this.zzh.get(v);
    }

    public final int zzb() {
        return this.zzf;
    }

    public static d1 zzc() {
        return (d1)e1.zzc.l();
    }

    public final i1 zze() {
        return this.zzj == null ? i1.zzc() : this.zzj;
    }

    public final String zzf() {
        return this.zzg;
    }

    public final List zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return this.zzl;
    }

    public final boolean zzj() {
        return this.zzm;
    }

    public final boolean zzk() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 0x40) != 0;
    }
}

