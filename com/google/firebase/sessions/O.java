package com.google.firebase.sessions;

import A5.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public o(s s0) {
        super();
    }

    public final FirebaseSessions getInstance() {
        Object object0 = A5.o.getApp(c.INSTANCE).get(FirebaseSessions.class);
        A.checkNotNullExpressionValue(object0, "Firebase.app[FirebaseSessions::class.java]");
        return (FirebaseSessions)object0;
    }
}

