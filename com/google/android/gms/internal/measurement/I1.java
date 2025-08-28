package com.google.android.gms.internal.measurement;

public final class i1 extends Q3 implements t4 {
    private static final i1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh;
    private String zzi;
    private String zzj;

    static {
        i1 i10 = new i1();
        i1.zzc = i10;
        Q3.j(i1.class, i10);
    }

    public i1() {
        super();
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(a1.a[v - 1]) {
            case 1: {
                return new i1();
            }
            case 2: {
                return new h1(0);
            }
            case 3: {
                return new G4(i1.zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", zzew.zzd.zzb.zzb(), "zzg", "zzh", "zzi", "zzj"});
            }
            case 4: {
                return i1.zzc;
            }
            case 5: {
                E4 e40 = i1.zzd;
                if(e40 == null) {
                    Class class0 = i1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = i1.zzd;
                        if(e40 == null) {
                            e40 = new L3(i1.zzc);
                            i1.zzd = e40;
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

    public static i1 o() {
        return i1.zzc;
    }

    public final zzew.zzd.zzb zza() {
        zzew.zzd.zzb zzew$zzd$zzb0 = zzew.zzd.zzb.zza(this.zzf);
        return zzew$zzd$zzb0 == null ? zzew.zzd.zzb.zza : zzew$zzd$zzb0;
    }

    public static i1 zzc() {
        return i1.zzc;
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzj;
    }

    public final String zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 8) != 0;
    }
}

