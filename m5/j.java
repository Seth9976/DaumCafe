package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class j implements e {
    public static final j a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;
    public static final d k;
    public static final d l;
    public static final d m;

    static {
        j.a = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.b = d.of("generator");
        j.c = d.of("identifier");
        j.d = d.of("appQualitySessionId");
        j.e = d.of("startedAt");
        j.f = d.of("endedAt");
        j.g = d.of("crashed");
        j.h = d.of("app");
        j.i = d.of("user");
        j.j = d.of("os");
        j.k = d.of("device");
        j.l = d.of("events");
        j.m = d.of("generatorType");
    }

    public void encode(E1 e10, f f0) {
        String s = e10.getGenerator();
        f0.add(j.b, s);
        byte[] arr_b = e10.getIdentifierUtf8Bytes();
        f0.add(j.c, arr_b);
        String s1 = e10.getAppQualitySessionId();
        f0.add(j.d, s1);
        long v = e10.getStartedAt();
        f0.add(j.e, v);
        Long long0 = e10.getEndedAt();
        f0.add(j.f, long0);
        boolean z = e10.isCrashed();
        f0.add(j.g, z);
        U0 u00 = e10.getApp();
        f0.add(j.h, u00);
        D1 d10 = e10.getUser();
        f0.add(j.i, d10);
        B1 b10 = e10.getOs();
        f0.add(j.j, b10);
        X0 x00 = e10.getDevice();
        f0.add(j.k, x00);
        List list0 = e10.getEvents();
        f0.add(j.l, list0);
        int v1 = e10.getGeneratorType();
        f0.add(j.m, v1);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((E1)object0), ((f)object1));
    }
}

