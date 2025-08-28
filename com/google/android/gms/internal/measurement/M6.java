package com.google.android.gms.internal.measurement;

import com.google.android.gms.measurement.internal.v2;
import java.util.List;

public final class m6 extends m {
    public final L5 d;

    public m6(L5 l50) {
        this.d = l50;
        super("getValue");
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        w2.zza("getValue", 2, list0);
        r r0 = v20.zza(((r)list0.get(0)));
        r r1 = v20.zza(((r)list0.get(1)));
        String s = r0.zzf();
        String s1 = ((v2)this.d).zza(s);
        return s1 != null ? new t(s1) : r1;
    }
}

