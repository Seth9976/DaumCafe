package M5;

import V5.d;
import V5.e;
import V5.f;

public final class t implements e {
    public static final t a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;

    static {
        t.a = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
        t.b = d.of("timestamp");
        t.c = d.of("type");
        t.d = d.of("app");
        t.e = d.of("device");
        t.f = d.of("log");
        t.g = d.of("rollouts");
    }

    public void encode(z1 z10, f f0) {
        long v = z10.getTimestamp();
        f0.add(t.b, v);
        String s = z10.getType();
        f0.add(t.c, s);
        n1 n10 = z10.getApp();
        f0.add(t.d, n10);
        q1 q10 = z10.getDevice();
        f0.add(t.e, q10);
        s1 s10 = z10.getLog();
        f0.add(t.f, s10);
        y1 y10 = z10.getRollouts();
        f0.add(t.g, y10);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((z1)object0), ((f)object1));
    }
}

