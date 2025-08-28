package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class m implements e {
    public static final m a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;

    static {
        m.a = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
        m.b = d.of("threads");
        m.c = d.of("exception");
        m.d = d.of("appExitInfo");
        m.e = d.of("signal");
        m.f = d.of("binaries");
    }

    public void encode(k1 k10, f f0) {
        List list0 = k10.getThreads();
        f0.add(m.b, list0);
        d1 d10 = k10.getException();
        f0.add(m.c, d10);
        J0 j00 = k10.getAppExitInfo();
        f0.add(m.d, j00);
        f1 f10 = k10.getSignal();
        f0.add(m.e, f10);
        List list1 = k10.getBinaries();
        f0.add(m.f, list1);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((k1)object0), ((f)object1));
    }
}

