package M5;

import V5.d;
import V5.e;
import V5.f;

public final class c implements e {
    public static final c a;
    public static final d b;
    public static final d c;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.b = d.of("key");
        c.c = d.of("value");
    }

    public void encode(M0 m00, f f0) {
        String s = m00.getKey();
        f0.add(c.b, s);
        String s1 = m00.getValue();
        f0.add(c.c, s1);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((M0)object0), ((f)object1));
    }
}

