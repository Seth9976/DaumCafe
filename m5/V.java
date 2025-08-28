package M5;

import V5.d;
import V5.e;
import V5.f;

public final class v implements e {
    public static final v a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;

    static {
        v.a = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.b = d.of("rolloutVariant");
        v.c = d.of("parameterKey");
        v.d = d.of("parameterValue");
        v.e = d.of("templateVersion");
    }

    public void encode(w1 w10, f f0) {
        v1 v10 = w10.getRolloutVariant();
        f0.add(v.b, v10);
        String s = w10.getParameterKey();
        f0.add(v.c, s);
        String s1 = w10.getParameterValue();
        f0.add(v.d, s1);
        long v = w10.getTemplateVersion();
        f0.add(v.e, v);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((w1)object0), ((f)object1));
    }
}

