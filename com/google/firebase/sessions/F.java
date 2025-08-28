package com.google.firebase.sessions;

import V5.d;
import V5.e;

public final class f implements e {
    public static final f a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.b = d.of("processName");
        f.c = d.of("pid");
        f.d = d.of("importance");
        f.e = d.of("defaultProcess");
    }

    public void encode(s s0, V5.f f0) {
        f0.add(f.b, s0.getProcessName());
        f0.add(f.c, s0.getPid());
        f0.add(f.d, s0.getImportance());
        f0.add(f.e, s0.isDefaultProcess());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((s)object0), ((V5.f)object1));
    }
}

