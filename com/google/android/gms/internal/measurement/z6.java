package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class Z6 implements E0 {
    public final E0 b;
    public static final Z6 c;

    static {
        Z6.c = new Z6();
    }

    public Z6() {
        super();
        this.b = H0.ofInstance(new a7());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (Y6)this.b.get();
    }

    public static boolean zza() {
        return ((a7)(((Y6)Z6.c.get()))).zza();
    }
}

