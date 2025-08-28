package p6;

import V5.d;
import V5.e;
import V5.f;

public final class a implements e {
    public static final a a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.b = d.of("rolloutId");
        a.c = d.of("variantId");
        a.d = d.of("parameterKey");
        a.e = d.of("parameterValue");
        a.f = d.of("templateVersion");
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((g)object0), ((f)object1));
    }

    public void encode(g g0, f f0) {
        String s = g0.getRolloutId();
        f0.add(a.b, s);
        String s1 = g0.getVariantId();
        f0.add(a.c, s1);
        String s2 = g0.getParameterKey();
        f0.add(a.d, s2);
        String s3 = g0.getParameterValue();
        f0.add(a.e, s3);
        long v = g0.getTemplateVersion();
        f0.add(a.f, v);
    }
}

