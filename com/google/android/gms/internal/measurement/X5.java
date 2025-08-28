package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class x5 implements E0 {
    public final E0 b;
    public static final x5 c;

    static {
        x5.c = new x5();
    }

    public x5() {
        super();
        this.b = H0.ofInstance(new z5());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (A5)this.b.get();
    }

    public static boolean zza() {
        return ((z5)(((A5)x5.c.get()))).zza();
    }

    public static boolean zzb() {
        return ((z5)(((A5)x5.c.get()))).zzb();
    }
}

