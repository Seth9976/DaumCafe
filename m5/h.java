package M5;

import V5.d;
import V5.e;
import V5.f;

public final class h implements e {
    public static final h a;
    public static final d b;

    static {
        h.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.b = d.of("clsId");
    }

    public void encode(T0 t00, f f0) {
        String s = t00.getClsId();
        f0.add(h.b, s);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((T0)object0), ((f)object1));
    }
}

