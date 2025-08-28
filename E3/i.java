package e3;

import W5.a;
import W5.b;

public final class i implements a {
    public static final int CODEGEN_VERSION = 2;
    public static final a CONFIG;

    static {
        i.CONFIG = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // W5.a
    public void configure(b b0) {
        b0.registerEncoder(v.class, d.a);
        b0.registerEncoder(l.class, d.a);
        b0.registerEncoder(B.class, g.a);
        b0.registerEncoder(r.class, g.a);
        b0.registerEncoder(x.class, e.a);
        b0.registerEncoder(n.class, e.a);
        b0.registerEncoder(e3.b.class, c.a);
        b0.registerEncoder(k.class, c.a);
        b0.registerEncoder(z.class, f.a);
        b0.registerEncoder(p.class, f.a);
        b0.registerEncoder(E.class, h.a);
        b0.registerEncoder(u.class, h.a);
    }
}

