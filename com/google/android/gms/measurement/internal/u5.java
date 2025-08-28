package com.google.android.gms.measurement.internal;

import java.util.Map;

public final class u5 implements V1 {
    public final s5 a;

    public u5(s5 s50, String s) {
        super();
        this.a = s50;
    }

    @Override  // com.google.android.gms.measurement.internal.V1
    public final void zza(String s, int v, Throwable throwable0, byte[] arr_b, Map map0) {
        this.a.r(true, v, throwable0, arr_b);
    }
}

