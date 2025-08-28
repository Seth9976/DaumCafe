package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class v6 implements E0 {
    public final E0 b;
    public static final v6 c;

    static {
        v6.c = new v6();
    }

    public v6() {
        super();
        this.b = H0.ofInstance(new x6());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (y6)this.b.get();
    }

    public static boolean zza() {
        return ((x6)(((y6)v6.c.get()))).zza();
    }

    public static boolean zzb() {
        return ((x6)(((y6)v6.c.get()))).zzb();
    }
}

