package com.google.android.gms.internal.measurement;

import java.util.logging.Logger;

public abstract class x3 extends k3 {
    public z3 a;
    public static final Logger b;
    public static final boolean c;

    static {
        x3.b = Logger.getLogger(x3.class.getName());
        x3.c = i5.e;
    }

    public static int a(int v, r4 r40, I4 i40) {
        return ((c3)r40).a(i40) + (x3.zzj(v << 3) << 1);
    }

    public static int zza(double f) {
        return 8;
    }

    public static int zza(float f) {
        return 4;
    }

    public static int zza(int v, double f) {
        return x3.zzj(v << 3) + 8;
    }

    public static int zza(int v, float f) {
        return x3.zzj(v << 3) + 4;
    }

    public static int zza(int v, a4 a40) {
        return x3.zzb(3, a40) + (x3.zzj(2, v) + (x3.zzj(8) << 1));
    }

    public static int zza(a4 a40) {
        int v = a40.zzb();
        return x3.zzj(v) + v;
    }

    public static int zza(boolean z) {
        return 1;
    }

    public static int zza(byte[] arr_b) {
        return x3.zzj(arr_b.length) + arr_b.length;
    }

    public abstract int zza();

    public abstract void zza(byte arg1);

    public abstract void zza(int arg1);

    public abstract void zza(int arg1, int arg2);

    public abstract void zza(int arg1, long arg2);

    public abstract void zza(int arg1, r4 arg2);

    public abstract void zza(int arg1, zzhu arg2);

    public abstract void zza(int arg1, String arg2);

    public abstract void zza(int arg1, boolean arg2);

    public abstract void zza(long arg1);

    public abstract void zza(r4 arg1);

    public abstract void zza(zzhu arg1);

    public abstract void zza(String arg1);

    public static int zzb(int v, a4 a40) {
        int v1 = a40.zzb();
        return x3.zzj(v1) + v1 + x3.zzj(v << 3);
    }

    public static int zzb(int v, r4 r40) {
        return x3.zzc(r40) + x3.zzj(24) + (x3.zzj(2, v) + (x3.zzj(8) << 1));
    }

    public static int zzb(int v, String s) {
        return x3.zzb(s) + x3.zzj(v << 3);
    }

    public static int zzb(int v, boolean z) {
        return x3.zzj(v << 3) + 1;
    }

    @Deprecated
    public static int zzb(r4 r40) {
        return ((Q3)r40).zzbw();
    }

    public static int zzb(zzhu zzhu0) {
        int v = zzhu0.zzb();
        return x3.zzj(v) + v;
    }

    public static int zzb(String s) {
        int v;
        try {
            v = j5.a(s);
            return x3.zzj(v) + v;
        }
        catch(zzms unused_ex) {
            v = s.getBytes(S3.a).length;
            return x3.zzj(v) + v;
        }
    }

    public static x3 zzb(byte[] arr_b) {
        return new w3(arr_b, arr_b.length);
    }

    public final void zzb() {
        if(this.zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzb(double f) {
        this.zza(Double.doubleToRawLongBits(f));
    }

    public final void zzb(float f) {
        this.zza(Float.floatToRawIntBits(f));
    }

    public abstract void zzb(int arg1);

    public final void zzb(int v, double f) {
        this.zza(v, Double.doubleToRawLongBits(f));
    }

    public final void zzb(int v, float f) {
        this.zza(v, Float.floatToRawIntBits(f));
    }

    public abstract void zzb(int arg1, int arg2);

    public abstract void zzb(int arg1, long arg2);

    public abstract void zzb(int arg1, zzhu arg2);

    public abstract void zzb(long arg1);

    public final void zzb(boolean z) {
        this.zza(((byte)z));
    }

    public static int zzc(int v, long v1) {
        return x3.zzj(v << 3) + 8;
    }

    public static int zzc(int v, zzhu zzhu0) {
        int v1 = zzhu0.zzb();
        return x3.zzj(v1) + v1 + x3.zzj(v << 3);
    }

    public static int zzc(long v) {
        return 8;
    }

    public static int zzc(r4 r40) {
        int v = ((Q3)r40).zzbw();
        return x3.zzj(v) + v;
    }

    public abstract void zzc(int arg1);

    public abstract void zzc(int arg1, int arg2);

    public static int zzd(int v) {
        return x3.zzg(v);
    }

    public static int zzd(int v, long v1) {
        return x3.zzg(v1) + x3.zzj(v << 3);
    }

    public static int zzd(int v, zzhu zzhu0) {
        return x3.zzc(3, zzhu0) + (x3.zzj(2, v) + (x3.zzj(8) << 1));
    }

    public static int zzd(long v) {
        return x3.zzg(v);
    }

    public abstract void zzd(int arg1, int arg2);

    public static int zze(int v) {
        return 4;
    }

    public static int zze(int v, int v1) {
        return x3.zzg(v1) + x3.zzj(v << 3);
    }

    public static int zze(int v, long v1) {
        return x3.zzj(v << 3) + 8;
    }

    public static int zze(long v) {
        return 8;
    }

    public static int zzf(int v) {
        return x3.zzg(v);
    }

    public static int zzf(int v, int v1) {
        return x3.zzj(v << 3) + 4;
    }

    public static int zzf(int v, long v1) {
        return x3.zzg(v1 >> 0x3F ^ v1 << 1) + x3.zzj(v << 3);
    }

    public static int zzf(long v) {
        return x3.zzg(v >> 0x3F ^ v << 1);
    }

    public static int zzg(int v) {
        return 4;
    }

    public static int zzg(int v, int v1) {
        return x3.zzg(v1) + x3.zzj(v << 3);
    }

    public static int zzg(int v, long v1) {
        return x3.zzg(v1) + x3.zzj(v << 3);
    }

    public static int zzg(long v) {
        return 640 - Long.numberOfLeadingZeros(v) * 9 >>> 6;
    }

    public static int zzh(int v) {
        return x3.zzj(v >> 0x1F ^ v << 1);
    }

    public static int zzh(int v, int v1) {
        return x3.zzj(v << 3) + 4;
    }

    public final void zzh(int v, long v1) {
        this.zzb(v, v1 >> 0x3F ^ v1 << 1);
    }

    public final void zzh(long v) {
        this.zzb(v >> 0x3F ^ v << 1);
    }

    public static int zzi(int v) {
        return x3.zzj(v << 3);
    }

    public static int zzi(int v, int v1) {
        return x3.zzj(v1 >> 0x1F ^ v1 << 1) + x3.zzj(v << 3);
    }

    public static int zzj(int v) {
        return 0x160 - Integer.numberOfLeadingZeros(v) * 9 >>> 6;
    }

    public static int zzj(int v, int v1) {
        return x3.zzj(v1) + x3.zzj(v << 3);
    }

    public final void zzk(int v) {
        this.zzc(v >> 0x1F ^ v << 1);
    }

    public final void zzk(int v, int v1) {
        this.zzd(v, v1 >> 0x1F ^ v1 << 1);
    }
}

