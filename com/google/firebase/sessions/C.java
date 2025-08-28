package com.google.firebase.sessions;

import V5.d;
import V5.e;
import V5.f;

public final class c implements e {
    public static final c a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.b = d.of("packageName");
        c.c = d.of("versionName");
        c.d = d.of("appBuildVersion");
        c.e = d.of("deviceManufacturer");
        c.f = d.of("currentProcessDetails");
        c.g = d.of("appProcessDetails");
    }

    public void encode(a a0, f f0) {
        f0.add(c.b, a0.getPackageName());
        f0.add(c.c, a0.getVersionName());
        f0.add(c.d, a0.getAppBuildVersion());
        f0.add(c.e, a0.getDeviceManufacturer());
        f0.add(c.f, a0.getCurrentProcessDetails());
        f0.add(c.g, a0.getAppProcessDetails());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((a)object0), ((f)object1));
    }
}

