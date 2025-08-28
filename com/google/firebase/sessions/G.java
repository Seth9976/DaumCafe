package com.google.firebase.sessions;

import V5.d;
import V5.e;
import V5.f;

public final class g implements e {
    public static final g a;
    public static final d b;
    public static final d c;
    public static final d d;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.b = d.of("eventType");
        g.c = d.of("sessionData");
        g.d = d.of("applicationInfo");
    }

    public void encode(C c0, f f0) {
        f0.add(g.b, c0.getEventType());
        f0.add(g.c, c0.getSessionData());
        f0.add(g.d, c0.getApplicationInfo());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((C)object0), ((f)object1));
    }
}

