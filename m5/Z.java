package M5;

import V5.d;
import V5.e;
import V5.f;

public final class z implements e {
    public static final z a;
    public static final d b;

    static {
        z.a = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.b = d.of("identifier");
    }

    public void encode(D1 d10, f f0) {
        String s = d10.getIdentifier();
        f0.add(z.b, s);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((D1)object0), ((f)object1));
    }
}

