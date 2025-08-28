package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class n implements e {
    public static final n a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;

    static {
        n.a = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
        n.b = d.of("type");
        n.c = d.of("reason");
        n.d = d.of("frames");
        n.e = d.of("causedBy");
        n.f = d.of("overflowCount");
    }

    public void encode(d1 d10, f f0) {
        String s = d10.getType();
        f0.add(n.b, s);
        String s1 = d10.getReason();
        f0.add(n.c, s1);
        List list0 = d10.getFrames();
        f0.add(n.d, list0);
        d1 d11 = d10.getCausedBy();
        f0.add(n.e, d11);
        int v = d10.getOverflowCount();
        f0.add(n.f, v);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((d1)object0), ((f)object1));
    }
}

