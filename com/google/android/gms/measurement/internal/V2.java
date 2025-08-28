package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.L5;
import java.util.Map;

public final class v2 implements L5 {
    public final String a;
    public final n2 b;

    public v2(n2 n20, String s) {
        super();
        this.a = s;
        this.b = n20;
    }

    @Override  // com.google.android.gms.internal.measurement.L5
    public final String zza(String s) {
        Map map0 = (Map)this.b.d.get(this.a);
        return map0 == null || !map0.containsKey(s) ? null : ((String)map0.get(s));
    }
}

