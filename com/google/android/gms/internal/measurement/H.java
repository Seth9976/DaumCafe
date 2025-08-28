package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

public final class h implements r {
    public final boolean b;

    public h(Boolean boolean0) {
        super();
        if(boolean0 == null) {
            this.b = false;
            return;
        }
        this.b = boolean0.booleanValue();
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? this.b == ((h)object0).b : false;
    }

    @Override
    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode();
    }

    @Override
    public final String toString() {
        return String.valueOf(this.b);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zza(String s, V2 v20, List list0) {
        boolean z = this.b;
        if(!"toString".equals(s)) {
            throw new IllegalArgumentException(Boolean.toString(z) + "." + s + " is not a function.");
        }
        return new t(Boolean.toString(z));
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zzc() {
        return new h(Boolean.valueOf(this.b));
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        return Boolean.valueOf(this.b);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        return this.b ? 1.0 : 0.0;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        return Boolean.toString(this.b);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return null;
    }
}

