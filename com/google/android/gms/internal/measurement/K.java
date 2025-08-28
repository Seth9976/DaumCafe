package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

public final class k implements r {
    public final r b;
    public final String c;

    public k() {
        super();
        this.b = r.zzc;
        this.c = "return";
    }

    public k(String s) {
        super();
        this.b = r.zzc;
        this.c = s;
    }

    public k(String s, r r0) {
        super();
        this.b = r0;
        this.c = s;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof k ? this.c.equals(((k)object0).c) && this.b.equals(((k)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        return this.b.hashCode() + this.c.hashCode() * 0x1F;
    }

    public final r zza() {
        return this.b;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zza(String s, V2 v20, List list0) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final String zzb() {
        return this.c;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zzc() {
        r r0 = this.b.zzc();
        return new k(this.c, r0);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return null;
    }
}

