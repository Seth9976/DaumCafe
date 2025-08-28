package com.google.android.gms.internal.measurement;

public abstract class u3 {
    public int a;
    public int b;
    public v3 c;

    public static t3 a(int v, byte[] arr_b) {
        t3 t30 = new t3(arr_b, v);
        try {
            t30.zza(v);
            return t30;
        }
        catch(zzjq zzjq0) {
            throw new IllegalArgumentException(zzjq0);
        }
    }

    public static long zza(long v) [...] // Inlined contents

    public abstract double zza();

    public abstract int zza(int arg1);

    public abstract float zzb();

    public abstract void zzb(int arg1);

    public abstract int zzc();

    public abstract void zzc(int arg1);

    public abstract int zzd();

    public abstract boolean zzd(int arg1);

    public static int zze(int v) [...] // Inlined contents

    public abstract int zze();

    public abstract int zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract int zzi();

    public abstract int zzj();

    public abstract long zzk();

    public abstract long zzl();

    public abstract long zzn();

    public abstract long zzo();

    public abstract long zzp();

    public abstract zzhu zzq();

    public abstract String zzr();

    public abstract String zzs();

    public abstract boolean zzt();

    public abstract boolean zzu();
}

