package L5;

import W5.a;

public final class b implements a {
    public static final int CODEGEN_VERSION = 2;
    public static final a CONFIG;

    static {
        b.CONFIG = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // W5.a
    public void configure(W5.b b0) {
        b0.registerEncoder(r.class, L5.a.a);
        b0.registerEncoder(c.class, L5.a.a);
    }
}

