package com.google.android.gms.internal.measurement;

import java.util.List;

public final class g4 extends f4 {
    @Override  // com.google.android.gms.internal.measurement.f4
    public final List a(Object object0, long v) {
        List list0 = (Y3)i5.r(object0, v);
        if(!((Y3)list0).zzc()) {
            int v1 = list0.size();
            list0 = ((Y3)list0).zza((v1 == 0 ? 10 : v1 << 1));
            i5.c(v, object0, list0);
        }
        return list0;
    }

    @Override  // com.google.android.gms.internal.measurement.f4
    public final void b(long v, Object object0, Object object1) {
        Y3 y30 = (Y3)i5.r(object0, v);
        Y3 y31 = (Y3)i5.r(object1, v);
        int v1 = y30.size();
        int v2 = y31.size();
        if(v1 > 0 && v2 > 0) {
            if(!y30.zzc()) {
                y30 = y30.zza(v2 + v1);
            }
            y30.addAll(y31);
        }
        if(v1 > 0) {
            y31 = y30;
        }
        i5.c(v, object0, y31);
    }

    @Override  // com.google.android.gms.internal.measurement.f4
    public final void c(Object object0, long v) {
        ((f3)(((Y3)i5.r(object0, v)))).i_();
    }
}

