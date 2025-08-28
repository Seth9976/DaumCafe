package com.google.android.gms.internal.measurement;

import java.util.List;

public final class b7 extends m {
    public final e7 d;

    public b7(e7 e70) {
        super("internal.logger");
        this.d = e70;
        d7 d70 = new d7(this, false, true);
        this.c.put("log", d70);
        N6 n60 = new N6("silent");  // 初始化器: Lcom/google/android/gms/internal/measurement/m;-><init>(Ljava/lang/String;)V
        this.c.put("silent", n60);
        ((m)this.c.get("silent")).zza("log", new d7(this, true, true));
        c7 c70 = new c7("unmonitored");  // 初始化器: Lcom/google/android/gms/internal/measurement/m;-><init>(Ljava/lang/String;)V
        this.c.put("unmonitored", c70);
        ((m)this.c.get("unmonitored")).zza("log", new d7(this, false, false));
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        return r.zzc;
    }
}

