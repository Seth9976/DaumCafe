package com.google.android.gms.internal.measurement;

import java.util.List;

public final class l1 extends Q3 implements t4 {
    private static final l1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private String zzg;
    private boolean zzh;
    private Y3 zzi;

    static {
        l1 l10 = new l1();
        l1.zzc = l10;
        Q3.j(l1.class, l10);
    }

    public l1() {
        super();
        this.zzg = "";
        this.zzi = H4.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(a1.a[v - 1]) {
            case 1: {
                return new l1();
            }
            case 2: {
                return new h1(1);
            }
            case 3: {
                return new G4(l1.zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001A", new Object[]{"zze", "zzf", zzew.zzf.zza.zzb(), "zzg", "zzh", "zzi"});
            }
            case 4: {
                return l1.zzc;
            }
            case 5: {
                E4 e40 = l1.zzd;
                if(e40 == null) {
                    Class class0 = l1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = l1.zzd;
                        if(e40 == null) {
                            e40 = new L3(l1.zzc);
                            l1.zzd = e40;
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

    public static l1 o() {
        return l1.zzc;
    }

    public final int zza() {
        return this.zzi.size();
    }

    public final zzew.zzf.zza zzb() {
        zzew.zzf.zza zzew$zzf$zza0 = zzew.zzf.zza.zza(this.zzf);
        return zzew$zzf$zza0 == null ? zzew.zzf.zza.zza : zzew$zzf$zza0;
    }

    public static l1 zzd() {
        return l1.zzc;
    }

    public final String zze() {
        return this.zzg;
    }

    public final List zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzh;
    }

    public final boolean zzh() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 1) != 0;
    }
}

