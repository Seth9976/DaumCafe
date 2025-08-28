package com.google.android.gms.internal.measurement;

import com.google.common.base.E0;
import com.google.common.base.H0;

public final class h6 implements E0 {
    public final E0 b;
    public static final h6 c;

    static {
        h6.c = new h6();
    }

    public h6() {
        super();
        this.b = H0.ofInstance(new j6());
    }

    @Override  // com.google.common.base.E0
    public final Object get() {
        return (g6)this.b.get();
    }

    public static boolean zza() {
        return ((j6)(((g6)h6.c.get()))).zza();
    }

    public static boolean zzb() {
        return ((j6)(((g6)h6.c.get()))).zzb();
    }

    public static boolean zzc() {
        return ((j6)(((g6)h6.c.get()))).zzc();
    }
}

