package com.google.android.gms.internal.common;

import java.util.Iterator;

public final class c extends b {
    public c() {
        super();
    }

    public final c zzb(Object object0) {
        this.zza(object0);
        return this;
    }

    public final c zzc(Iterator iterator0) {
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.zza(object0);
        }
        return this;
    }
}

