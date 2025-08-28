package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class i6 implements E0 {
    public final E0 b;
    public static final i6 c;

    static {
        i6.c = new i6();
    }

    public i6() {
        super();
        this.b = H0.ofInstance(new k6());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (l6)this.b.get();
    }

    public static boolean zza() {
        return ((k6)(((l6)i6.c.get()))).zza();
    }
}

