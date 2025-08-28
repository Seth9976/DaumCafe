package com.google.firebase.sessions;

import V5.d;
import V5.f;

public final class e implements V5.e {
    public static final e a;
    public static final d b;
    public static final d c;
    public static final d d;

    static {
        e.a = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.b = d.of("performance");
        e.c = d.of("crashlytics");
        e.d = d.of("sessionSamplingRate");
    }

    public void encode(j j0, f f0) {
        f0.add(e.b, j0.getPerformance());
        f0.add(e.c, j0.getCrashlytics());
        f0.add(e.d, j0.getSessionSamplingRate());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((j)object0), ((f)object1));
    }
}

