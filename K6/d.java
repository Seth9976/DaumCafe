package k6;

import W5.a;
import W5.b;

public final class d implements a {
    public static final int CODEGEN_VERSION = 2;
    public static final a CONFIG;

    static {
        d.CONFIG = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // W5.a
    public void configure(b b0) {
        b0.registerEncoder(z.class, c.a);
        b0.registerEncoder(l6.d.class, k6.b.a);
        b0.registerEncoder(l6.b.class, k6.a.a);
    }
}

