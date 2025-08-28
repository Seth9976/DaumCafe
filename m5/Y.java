package M5;

import V5.d;
import V5.e;
import V5.f;

public final class y implements e {
    public static final y a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;

    static {
        y.a = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
        y.b = d.of("platform");
        y.c = d.of("version");
        y.d = d.of("buildVersion");
        y.e = d.of("jailbroken");
    }

    public void encode(B1 b10, f f0) {
        int v = b10.getPlatform();
        f0.add(y.b, v);
        String s = b10.getVersion();
        f0.add(y.c, s);
        String s1 = b10.getBuildVersion();
        f0.add(y.d, s1);
        boolean z = b10.isJailbroken();
        f0.add(y.e, z);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((B1)object0), ((f)object1));
    }
}

