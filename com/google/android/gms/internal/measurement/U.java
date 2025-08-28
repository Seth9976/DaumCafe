package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class u implements r {
    public final String b;
    public final ArrayList c;

    public u(String s, List list0) {
        super();
        this.b = s;
        ArrayList arrayList0 = new ArrayList();
        this.c = arrayList0;
        arrayList0.addAll(list0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        String s = this.b;
        if(s != null) {
            if(!s.equals(((u)object0).b)) {
                return false;
            }
        }
        else if(((u)object0).b != null) {
            return false;
        }
        ArrayList arrayList0 = ((u)object0).c;
        return this.c == null ? arrayList0 == null : this.c.equals(arrayList0);
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.b == null ? 0 : this.b.hashCode();
        ArrayList arrayList0 = this.c;
        if(arrayList0 != null) {
            v = arrayList0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zza(String s, V2 v20, List list0) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final String zza() {
        return this.b;
    }

    public final ArrayList zzb() {
        return this.c;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zzc() {
        return this;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return null;
    }
}

