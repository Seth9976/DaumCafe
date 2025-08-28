package com.google.firebase.sessions;

import A5.c;
import A5.o;
import kotlin.jvm.internal.A;

public final class v {
    public static final v a;

    static {
        v.a = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final w getInstance() {
        Object object0 = o.getApp(c.INSTANCE).get(w.class);
        A.checkNotNullExpressionValue(object0, "Firebase.app[SessionDatastore::class.java]");
        return (w)object0;
    }
}

