package M5;

import V5.d;
import V5.e;
import V5.f;

public final class o implements e {
    public static final o a;
    public static final d b;
    public static final d c;
    public static final d d;

    static {
        o.a = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        o.b = d.of("name");
        o.c = d.of("code");
        o.d = d.of("address");
    }

    public void encode(f1 f10, f f0) {
        String s = f10.getName();
        f0.add(o.b, s);
        String s1 = f10.getCode();
        f0.add(o.c, s1);
        long v = f10.getAddress();
        f0.add(o.d, v);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((f1)object0), ((f)object1));
    }
}

