package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

public final class i7 extends m {
    public final z4 d;
    public final HashMap e;

    public i7(z4 z40) {
        super("require");
        this.e = new HashMap();
        this.d = z40;
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        w2.zza("require", 1, list0);
        String s = v20.zza(((r)list0.get(0))).zzf();
        HashMap hashMap0 = this.e;
        if(hashMap0.containsKey(s)) {
            return (r)hashMap0.get(s);
        }
        r r0 = this.d.zza(s);
        if(r0 instanceof m) {
            hashMap0.put(s, ((m)r0));
        }
        return r0;
    }
}

