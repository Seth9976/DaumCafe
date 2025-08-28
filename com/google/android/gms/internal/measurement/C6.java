package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class c6 implements E0 {
    public final E0 b;
    public static final c6 c;

    static {
        c6.c = new c6();
    }

    public c6() {
        super();
        this.b = H0.ofInstance(new e6());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (f6)this.b.get();
    }

    public static boolean zza() {
        return ((e6)(((f6)c6.c.get()))).zza();
    }

    public static boolean zzb() {
        return ((e6)(((f6)c6.c.get()))).zzb();
    }
}

