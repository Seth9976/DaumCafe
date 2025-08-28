package com.google.android.gms.internal.measurement;

import java.net.URL;
import java.net.URLConnection;

public abstract class e0 {
    public static final g0 a;

    static {
        e0.a = new g0();  // 初始化器: Lcom/google/android/gms/internal/measurement/e0;-><init>()V
    }

    public e0() {
        super();
    }

    public static e0 zza() {
        __monitor_enter(e0.class);
        __monitor_exit(e0.class);
        return e0.a;
    }

    public abstract URLConnection zza(URL arg1, String arg2);
}

