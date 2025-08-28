package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class b6 implements E0 {
    public final E0 b;
    public static final b6 c;

    static {
        b6.c = new b6();
    }

    public b6() {
        super();
        this.b = H0.ofInstance(new d6());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (a6)this.b.get();
    }

    public static boolean zza() {
        return ((d6)(((a6)b6.c.get()))).zza();
    }

    public static boolean zzb() {
        return ((d6)(((a6)b6.c.get()))).zzb();
    }
}

