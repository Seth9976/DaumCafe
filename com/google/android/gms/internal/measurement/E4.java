package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class e4 extends m {
    public final d d;

    public e4(d d0) {
        super("internal.eventLogger");
        this.d = d0;
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        w2.zza(this.b, 3, list0);
        String s = v20.zza(((r)list0.get(0))).zzf();
        long v = (long)w2.zza(((double)v20.zza(((r)list0.get(1))).zze()));
        r r0 = v20.zza(((r)list0.get(2)));
        Map map0 = r0 instanceof q ? w2.zza(((q)r0)) : new HashMap();
        this.d.zza(s, v, map0);
        return r.zzc;
    }
}

