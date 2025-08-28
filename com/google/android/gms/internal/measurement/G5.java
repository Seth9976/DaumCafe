package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

public final class g5 extends h5 {
    public g5(Unsafe unsafe0) {
        super(unsafe0);
    }

    @Override  // com.google.android.gms.internal.measurement.h5
    public final double zza(Object object0, long v) {
        return Double.longBitsToDouble(this.zze(object0, v));
    }

    @Override  // com.google.android.gms.internal.measurement.h5
    public final void zza(Object object0, long v, byte b) {
        if(i5.g) {
            i5.m(object0, v, b);
            return;
        }
        i5.p(object0, v, b);
    }

    @Override  // com.google.android.gms.internal.measurement.h5
    public final void zza(Object object0, long v, double f) {
        this.zza(object0, v, Double.doubleToLongBits(f));
    }

    @Override  // com.google.android.gms.internal.measurement.h5
    public final void zza(Object object0, long v, float f) {
        this.zza(object0, v, Float.floatToIntBits(f));
    }

    @Override  // com.google.android.gms.internal.measurement.h5
    public final void zza(Object object0, long v, boolean z) {
        if(i5.g) {
            i5.m(object0, v, ((byte)z));
            return;
        }
        i5.p(object0, v, ((byte)z));
    }

    @Override  // com.google.android.gms.internal.measurement.h5
    public final float zzb(Object object0, long v) {
        return Float.intBitsToFloat(this.zzd(object0, v));
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.android.gms.internal.measurement.h5
    public final boolean zzc(Object object0, long v) {
        return i5.g ? ((byte)(i5.c.zzd(object0, -4L & v) >>> ((int)((~v & 3L) << 3)))) != 0 : ((byte)(i5.c.zzd(object0, -4L & v) >>> ((int)((v & 3L) << 3)))) != 0;
    }
}

