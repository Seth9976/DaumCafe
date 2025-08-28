package com.google.android.gms.internal.measurement;

import java.util.List;

public final class y1 extends Q3 implements t4 {
    private static final y1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private long zzf;
    private String zzg;
    private int zzh;
    private Y3 zzi;
    private Y3 zzj;
    private Y3 zzk;
    private String zzl;
    private boolean zzm;
    private Y3 zzn;
    private Y3 zzo;
    private String zzp;
    private String zzq;
    private t1 zzr;
    private z1 zzs;
    private C1 zzt;

    static {
        y1 y10 = new y1();
        y1.zzc = y10;
        Q3.j(y1.class, y10);
    }

    public y1() {
        super();
        this.zzg = "";
        this.zzi = H4.zzd();
        this.zzj = H4.zzd();
        this.zzk = H4.zzd();
        this.zzl = "";
        this.zzn = H4.zzd();
        this.zzo = H4.zzd();
        this.zzp = "";
        this.zzq = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new y1();
            }
            case 2: {
                return new x1(y1.zzc);  // 初始化器: Lcom/google/android/gms/internal/measurement/M3;-><init>(Lcom/google/android/gms/internal/measurement/Q3;)V
            }
            case 3: {
                return new G4(y1.zzc, "\u0001\u000F\u0000\u0001\u0001\u0011\u000F\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001B\u0005\u001B\u0006\u001B\u0007ဈ\u0003\bဇ\u0004\t\u001B\n\u001B\u000Bဈ\u0005\u000Eဈ\u0006\u000Fဉ\u0007\u0010ဉ\b\u0011ဉ\t", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", B1.class, "zzj", w1.class, "zzk", c1.class, "zzl", "zzm", "zzn", l2.class, "zzo", u1.class, "zzp", "zzq", "zzr", "zzs", "zzt"});
            }
            case 4: {
                return y1.zzc;
            }
            case 5: {
                E4 e40 = y1.zzd;
                if(e40 == null) {
                    Class class0 = y1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = y1.zzd;
                        if(e40 == null) {
                            e40 = new L3(y1.zzc);
                            y1.zzd = e40;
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

    public static void o(y1 y10) {
        y10.getClass();
        y10.zzk = H4.zzd();
    }

    public static void p(y1 y10, int v, w1 w10) {
        y10.getClass();
        w10.getClass();
        Y3 y30 = y10.zzj;
        if(!y30.zzc()) {
            y10.zzj = Q3.f(y30);
        }
        y10.zzj.set(v, w10);
    }

    public final int zza() {
        return this.zzn.size();
    }

    public final w1 zza(int v) {
        return (w1)this.zzj.get(v);
    }

    public final int zzb() {
        return this.zzj.size();
    }

    public final long zzc() {
        return this.zzf;
    }

    public final t1 zzd() {
        return this.zzr == null ? t1.zzb() : this.zzr;
    }

    public static x1 zze() {
        return (x1)y1.zzc.l();
    }

    public static y1 zzg() {
        return y1.zzc;
    }

    public final C1 zzh() {
        return this.zzt == null ? C1.zzb() : this.zzt;
    }

    public final String zzi() {
        return this.zzg;
    }

    public final String zzj() {
        return this.zzp;
    }

    public final List zzk() {
        return this.zzk;
    }

    public final List zzl() {
        return this.zzo;
    }

    public final List zzm() {
        return this.zzn;
    }

    public final List zzn() {
        return this.zzi;
    }

    public final boolean zzo() {
        return this.zzm;
    }

    public final boolean zzp() {
        return (this.zze & 0x80) != 0;
    }

    public final boolean zzq() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzr() {
        return (this.zze & 0x200) != 0;
    }

    public final boolean zzs() {
        return (this.zze & 1) != 0;
    }
}

