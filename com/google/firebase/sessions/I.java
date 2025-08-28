package com.google.firebase.sessions;

import W5.a;
import W5.b;

public final class i implements a {
    public static final int CODEGEN_VERSION = 2;
    public static final a CONFIG;

    static {
        i.CONFIG = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // W5.a
    public void configure(b b0) {
        b0.registerEncoder(C.class, g.a);
        b0.registerEncoder(I.class, h.a);
        b0.registerEncoder(j.class, e.a);
        b0.registerEncoder(com.google.firebase.sessions.b.class, d.a);
        b0.registerEncoder(com.google.firebase.sessions.a.class, c.a);
        b0.registerEncoder(s.class, f.a);
    }
}

