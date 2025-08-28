package com.google.android.gms.internal.measurement;

import java.util.List;

public final class m2 extends Q3 implements t4 {
    private static final m2 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private Y3 zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private double zzk;

    static {
        m2 m20 = new m2();
        m2.zzc = m20;
        Q3.j(m2.class, m20);
    }

    public m2() {
        super();
        this.zzg = H4.zzd();
        this.zzh = "";
        this.zzi = "";
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(i2.a[v - 1]) {
            case 1: {
                return new m2();
            }
            case 2: {
                return new h1(16);
            }
            case 3: {
                return new G4(m2.zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001B\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", zzfp.zzd.zzb.zzb(), "zzg", m2.class, "zzh", "zzi", "zzj", "zzk"});
            }
            case 4: {
                return m2.zzc;
            }
            case 5: {
                E4 e40 = m2.zzd;
                if(e40 == null) {
                    Class class0 = m2.class;
                    __monitor_enter(class0);
                    try {
                        e40 = m2.zzd;
                        if(e40 == null) {
                            e40 = new L3(m2.zzc);
                            m2.zzd = e40;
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

    public static m2 o() {
        return m2.zzc;
    }

    public final double zza() {
        return this.zzk;
    }

    public final zzfp.zzd.zzb zzb() {
        zzfp.zzd.zzb zzfp$zzd$zzb0 = zzfp.zzd.zzb.zza(this.zzf);
        return zzfp$zzd$zzb0 == null ? zzfp.zzd.zzb.zza : zzfp$zzd$zzb0;
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzi;
    }

    public final List zzf() {
        return this.zzg;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 4) != 0;
    }
}

