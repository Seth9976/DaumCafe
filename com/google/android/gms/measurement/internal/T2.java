package com.google.android.gms.measurement.internal;

import androidx.collection.K;
import androidx.collection.f;
import com.google.android.gms.internal.measurement.B;
import com.google.android.gms.internal.measurement.y1;
import u4.s;

public final class t2 extends K {
    public final n2 j;

    public t2(n2 n20) {
        this.j = n20;
        super(20);
    }

    @Override  // androidx.collection.K
    public final Object a(Object object0) {
        s.checkNotEmpty(((String)object0));
        n2 n20 = this.j;
        n20.zzak();
        s.checkNotEmpty(((String)object0));
        if(!n20.zzl(((String)object0))) {
            return null;
        }
        f f0 = n20.h;
        if(f0.containsKey(((String)object0)) && f0.get(((String)object0)) != null) {
            n20.e(((String)object0), ((y1)f0.get(((String)object0))));
            return (B)n20.j.snapshot().get(((String)object0));
        }
        n20.o(((String)object0));
        return (B)n20.j.snapshot().get(((String)object0));
    }
}

