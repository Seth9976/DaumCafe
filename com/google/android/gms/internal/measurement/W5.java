package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class w5 implements E0 {
    public final E0 b;
    public static final w5 c;

    static {
        w5.c = new w5();
    }

    public w5() {
        super();
        this.b = H0.ofInstance(new y5());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (v5)this.b.get();
    }

    public static long zza() {
        return ((y5)(((v5)w5.c.get()))).zza();
    }
}

