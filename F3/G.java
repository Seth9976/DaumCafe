package f3;

import V5.d;
import V5.e;
import V5.f;
import com.google.common.base.z;
import i3.l;

public final class g implements e {
    public static final g a;
    public static final d b;
    public static final d c;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.b = z.f(1, d.builder("startMs"));
        g.c = z.f(2, d.builder("endMs"));
    }

    public void encode(l l0, f f0) {
        f0.add(g.b, l0.getStartMs());
        f0.add(g.c, l0.getEndMs());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((l)object0), ((f)object1));
    }
}

