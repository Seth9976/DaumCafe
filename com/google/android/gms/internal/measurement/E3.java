package com.google.android.gms.internal.measurement;

import B.e;
import java.io.IOException;

public abstract class e3 implements u4 {
    public e3() {
        super();
    }

    public final String a() {
        return e.o("Reading ", this.getClass().getName(), " from a byte array threw an IOException (should never happen).");
    }

    @Override
    public Object clone() {
        return this.zzae();
    }

    public abstract e3 zza(u3 arg1, B3 arg2);

    public e3 zza(byte[] arr_b, int v, int v1) {
        try {
            t3 t30 = u3.a(v1, arr_b);
            this.zzb(t30, B3.c);
            t30.zzb(0);
            return this;
        }
        catch(zzjq zzjq0) {
            throw zzjq0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a(), iOException0);
        }
    }

    public e3 zza(byte[] arr_b, int v, int v1, B3 b30) {
        try {
            t3 t30 = u3.a(v1, arr_b);
            this.zzb(t30, b30);
            t30.zzb(0);
            return this;
        }
        catch(zzjq zzjq0) {
            throw zzjq0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a(), iOException0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.u4
    public final u4 zza(byte[] arr_b) {
        return this.zza(arr_b, 0, arr_b.length);
    }

    @Override  // com.google.android.gms.internal.measurement.u4
    public final u4 zza(byte[] arr_b, B3 b30) {
        return this.zza(arr_b, 0, arr_b.length, b30);
    }

    public abstract e3 zzae();

    @Override  // com.google.android.gms.internal.measurement.u4
    public abstract r4 zzah();

    @Override  // com.google.android.gms.internal.measurement.u4
    public abstract r4 zzai();

    public u4 zzb(u3 u30, B3 b30) {
        return this.zza(u30, b30);
    }

    @Override  // com.google.android.gms.internal.measurement.u4
    public abstract r4 zzcf();

    @Override  // com.google.android.gms.internal.measurement.u4
    public abstract boolean zzci();
}

