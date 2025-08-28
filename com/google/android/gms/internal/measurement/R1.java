package com.google.android.gms.internal.measurement;

public final class r1 extends Q3 implements t4 {
    private static final r1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        r1 r10 = new r1();  // 初始化器: Lcom/google/android/gms/internal/measurement/Q3;-><init>()V
        r1.zzc = r10;
        Q3.j(r1.class, r10);
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new r1();  // 初始化器: Lcom/google/android/gms/internal/measurement/Q3;-><init>()V
            }
            case 2: {
                return new h1(4);
            }
            case 3: {
                return new G4(r1.zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zzfc.zza.zze.zzb(), "zzg", zzfc.zza.zze.zzb()});
            }
            case 4: {
                return r1.zzc;
            }
            case 5: {
                E4 e40 = r1.zzd;
                if(e40 == null) {
                    Class class0 = r1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = r1.zzd;
                        if(e40 == null) {
                            e40 = new L3(r1.zzc);
                            r1.zzd = e40;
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

    public static r1 o() {
        return r1.zzc;
    }

    public final zzfc.zza.zze zzb() {
        zzfc.zza.zze zzfc$zza$zze0 = zzfc.zza.zze.zza(this.zzg);
        return zzfc$zza$zze0 == null ? zzfc.zza.zze.zza : zzfc$zza$zze0;
    }

    public final zzfc.zza.zze zzc() {
        zzfc.zza.zze zzfc$zza$zze0 = zzfc.zza.zze.zza(this.zzf);
        return zzfc$zza$zze0 == null ? zzfc.zza.zze.zza : zzfc$zza$zze0;
    }
}

