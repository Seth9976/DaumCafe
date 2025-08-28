package f3;

import W5.a;
import W5.b;
import i3.f;
import i3.j;
import i3.l;

public final class h implements a {
    public static final int CODEGEN_VERSION = 2;
    public static final a CONFIG;

    static {
        h.CONFIG = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // W5.a
    public void configure(b b0) {
        b0.registerEncoder(y.class, e.a);
        b0.registerEncoder(i3.b.class, f3.a.a);
        b0.registerEncoder(l.class, g.a);
        b0.registerEncoder(i3.h.class, d.a);
        b0.registerEncoder(f.class, c.a);
        b0.registerEncoder(i3.d.class, f3.b.a);
        b0.registerEncoder(j.class, f3.f.a);
    }
}

