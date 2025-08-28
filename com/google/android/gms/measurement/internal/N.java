package com.google.android.gms.measurement.internal;

import android.database.Cursor;

public final class n implements r {
    public static final n zza;

    static {
        n.zza = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.android.gms.measurement.internal.r
    public final Object zza(Cursor cursor0) {
        return f3.zza(cursor0.getString(0), cursor0.getInt(1));
    }
}

