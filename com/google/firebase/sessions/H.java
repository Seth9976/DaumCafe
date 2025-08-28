package com.google.firebase.sessions;

import V5.d;
import V5.e;
import V5.f;

public final class h implements e {
    public static final h a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;

    static {
        h.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.b = d.of("sessionId");
        h.c = d.of("firstSessionId");
        h.d = d.of("sessionIndex");
        h.e = d.of("eventTimestampUs");
        h.f = d.of("dataCollectionStatus");
        h.g = d.of("firebaseInstallationId");
    }

    public void encode(I i0, f f0) {
        f0.add(h.b, i0.getSessionId());
        f0.add(h.c, i0.getFirstSessionId());
        f0.add(h.d, i0.getSessionIndex());
        f0.add(h.e, i0.getEventTimestampUs());
        f0.add(h.f, i0.getDataCollectionStatus());
        f0.add(h.g, i0.getFirebaseInstallationId());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((I)object0), ((f)object1));
    }
}

