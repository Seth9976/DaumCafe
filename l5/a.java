package L5;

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
        a.c = d.of("parameterKey");
        a.d = d.of("parameterValue");
        a.e = d.of("variantId");
        a.f = d.of("templateVersion");
    }

    public void encode(r r0, f f0) {
        String s = r0.getRolloutId();
        f0.add(a.b, s);
        String s1 = r0.getParameterKey();
        f0.add(a.c, s1);
        String s2 = r0.getParameterValue();
        f0.add(a.d, s2);
        String s3 = r0.getVariantId();
        f0.add(a.e, s3);
        long v = r0.getTemplateVersion();
        f0.add(a.f, v);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((r)object0), ((f)object1));
    }
}

