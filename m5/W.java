package M5;

import V5.d;
import V5.e;
import V5.f;

public final class w implements e {
    public static final w a;
    public static final d b;
    public static final d c;

    static {
        w.a = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
        w.b = d.of("rolloutId");
        w.c = d.of("variantId");
    }

    public void encode(v1 v10, f f0) {
        String s = v10.getRolloutId();
        f0.add(w.b, s);
        String s1 = v10.getVariantId();
        f0.add(w.c, s1);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((v1)object0), ((f)object1));
    }
}

