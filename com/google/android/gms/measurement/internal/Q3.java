package com.google.android.gms.measurement.internal;

import java.util.Comparator;

public final class q3 implements Comparator {
    public static final q3 zza;

    static {
        q3.zza = new q3();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return Long.compare(((long)(((Long)object0))), ((long)(((Long)object1))));
    }
}

