package com.google.android.gms.internal.measurement;

public final class q1 extends Q3 implements t4 {
    private static final q1 zzc;
    private static volatile E4 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        q1 q10 = new q1();  // 初始化器: Lcom/google/android/gms/internal/measurement/Q3;-><init>()V
        q1.zzc = q10;
        Q3.j(q1.class, q10);
    }

    @Override  // com.google.android.gms.internal.measurement.Q3
    public final Object h(int v) {
        switch(p1.a[v - 1]) {
            case 1: {
                return new q1();  // 初始化器: Lcom/google/android/gms/internal/measurement/Q3;-><init>()V
            }
            case 2: {
                return new h1(3);
            }
            case 3: {
                return new G4(q1.zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zzfc.zza.zze.zzb(), "zzg", zzfc.zza.zzd.zzb()});
            }
            case 4: {
                return q1.zzc;
            }
            case 5: {
                E4 e40 = q1.zzd;
                if(e40 == null) {
                    Class class0 = q1.class;
                    __monitor_enter(class0);
                    try {
                        e40 = q1.zzd;
                        if(e40 == null) {
                            e40 = new L3(q1.zzc);
                            q1.zzd = e40;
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

    public static q1 o() {
        return q1.zzc;
    }

    public final zzfc.zza.zzd zzb() {
        zzfc.zza.zzd zzfc$zza$zzd0 = zzfc.zza.zzd.zza(this.zzg);
        return zzfc$zza$zzd0 == null ? zzfc.zza.zzd.zza : zzfc$zza$zzd0;
    }

    public final zzfc.zza.zze zzc() {
        zzfc.zza.zze zzfc$zza$zze0 = zzfc.zza.zze.zza(this.zzf);
        return zzfc$zza$zze0 == null ? zzfc.zza.zze.zza : zzfc$zza$zze0;
    }
}

