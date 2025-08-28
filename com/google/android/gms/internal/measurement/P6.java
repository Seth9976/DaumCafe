package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class p6 implements E0 {
    public final E0 b;
    public static final p6 c;

    static {
        p6.c = new p6();
    }

    public p6() {
        super();
        this.b = H0.ofInstance(new r6());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (s6)this.b.get();
    }

    public static boolean zza() {
        return ((r6)(((s6)p6.c.get()))).zza();
    }
}

