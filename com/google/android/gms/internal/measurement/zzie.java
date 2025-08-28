package com.google.android.gms.internal.measurement;

import a6.d;
import androidx.compose.animation.j0;
import java.nio.charset.Charset;

class zzie extends zzif {
    protected final byte[] zzb;

    public zzie(byte[] arr_b) {
        super();
        arr_b.getClass();
        this.zzb = arr_b;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof zzhu)) {
            return false;
        }
        if(this.zzb() != ((zzhu)object0).zzb()) {
            return false;
        }
        if(this.zzb() == 0) {
            return true;
        }
        if(object0 instanceof zzie) {
            int v = this.zza();
            int v1 = ((zzie)object0).zza();
            return v == 0 || v1 == 0 || v == v1 ? this.zza(((zzie)object0), 0, this.zzb()) : false;
        }
        return object0.equals(this);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public byte zza(int v) {
        return this.zzb[v];
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public final zzhu zza(int v, int v1) {
        int v2 = zzhu.zza(0, v1, this.zzb());
        return v2 == 0 ? zzhu.zza : new zzhy(this.zzb, this.zze(), v2);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public final String zza(Charset charset0) {
        int v = this.zzb();
        return new String(this.zzb, this.zze(), v, charset0);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public final void zza(k3 k30) {
        int v = this.zzb();
        k30.zza(this.zzb, this.zze(), v);
    }

    @Override  // com.google.android.gms.internal.measurement.zzif
    public final boolean zza(zzhu zzhu0, int v, int v1) {
        if(v1 > zzhu0.zzb()) {
            throw new IllegalArgumentException("Length too large: " + v1 + this.zzb());
        }
        if(v1 > zzhu0.zzb()) {
            throw new IllegalArgumentException(j0.m(v1, zzhu0.zzb(), "Ran off end of other: 0, ", ", "));
        }
        if(zzhu0 instanceof zzie) {
            byte[] arr_b = this.zzb;
            byte[] arr_b1 = ((zzie)zzhu0).zzb;
            int v2 = this.zze();
            int v3 = this.zze();
            for(int v4 = ((zzie)zzhu0).zze(); v3 < v2 + v1; ++v4) {
                if(arr_b[v3] != arr_b1[v4]) {
                    return false;
                }
                ++v3;
            }
            return true;
        }
        return zzhu0.zza(0, v1).equals(this.zza(0, v1));
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public byte zzb(int v) {
        return this.zzb[v];
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public int zzb() {
        return this.zzb.length;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public final int zzb(int v, int v1, int v2) {
        byte[] arr_b = this.zzb;
        int v3 = this.zze();
        for(int v4 = v3; v4 < v3 + v2; ++v4) {
            v = v * 0x1F + arr_b[v4];
        }
        return v;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhu
    public final boolean zzd() {
        int v = this.zze();
        int v1 = this.zzb();
        j5.a.getClass();
        return d.c(this.zzb, v, v1 + v);
    }

    public int zze() {
        return 0;
    }
}

