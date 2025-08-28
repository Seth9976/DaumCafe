package com.google.firebase.sessions;

import V5.e;
import V5.f;

public final class d implements e {
    public static final d a;
    public static final V5.d b;
    public static final V5.d c;
    public static final V5.d d;
    public static final V5.d e;
    public static final V5.d f;
    public static final V5.d g;

    static {
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.b = V5.d.of("appId");
        d.c = V5.d.of("deviceModel");
        d.d = V5.d.of("sessionSdkVersion");
        d.e = V5.d.of("osVersion");
        d.f = V5.d.of("logEnvironment");
        d.g = V5.d.of("androidAppInfo");
    }

    public void encode(b b0, f f0) {
        f0.add(d.b, b0.getAppId());
        f0.add(d.c, b0.getDeviceModel());
        f0.add(d.d, b0.getSessionSdkVersion());
        f0.add(d.e, b0.getOsVersion());
        f0.add(d.f, b0.getLogEnvironment());
        f0.add(d.g, b0.getAndroidAppInfo());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((b)object0), ((f)object1));
    }
}

