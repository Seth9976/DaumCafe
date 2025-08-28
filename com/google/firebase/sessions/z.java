package com.google.firebase.sessions;

import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.g;

public final class z {
    public static final z INSTANCE;
    public static final c a;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.a = g.stringKey("session_id");
    }

    public final c getSESSION_ID() {
        return z.a;
    }
}

