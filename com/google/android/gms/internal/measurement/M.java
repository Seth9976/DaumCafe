package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public abstract class m implements l, r {
    public final String b;
    public final HashMap c;

    public m(String s) {
        super();
        this.c = new HashMap();
        this.b = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        return this.b == null ? false : this.b.equals(((m)object0).b);
    }

    @Override
    public int hashCode() {
        return this.b == null ? 0 : this.b.hashCode();
    }

    public abstract r zza(V2 arg1, List arg2);

    // 去混淆评级： 低(20)
    @Override  // com.google.android.gms.internal.measurement.l
    public final r zza(String s) {
        return this.c.containsKey(s) ? ((r)this.c.get(s)) : r.zzc;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zza(String s, V2 v20, List list0) {
        return "toString".equals(s) ? new t(this.b) : o.zza(this, new t(s), v20, list0);
    }

    public final String zza() {
        return this.b;
    }

    @Override  // com.google.android.gms.internal.measurement.l
    public final void zza(String s, r r0) {
        HashMap hashMap0 = this.c;
        if(r0 == null) {
            hashMap0.remove(s);
            return;
        }
        hashMap0.put(s, r0);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public r zzc() {
        return this;
    }

    @Override  // com.google.android.gms.internal.measurement.l
    public final boolean zzc(String s) {
        return this.c.containsKey(s);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        return NaN;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        return this.b;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return o.zza(this.c);
    }
}

