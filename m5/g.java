package M5;

import V5.d;
import V5.e;
import V5.f;

public final class g implements e {
    public static final g a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.b = d.of("identifier");
        g.c = d.of("version");
        g.d = d.of("displayVersion");
        g.e = d.of("organization");
        g.f = d.of("installationUuid");
        g.g = d.of("developmentPlatform");
        g.h = d.of("developmentPlatformVersion");
    }

    public void encode(U0 u00, f f0) {
        String s = u00.getIdentifier();
        f0.add(g.b, s);
        String s1 = u00.getVersion();
        f0.add(g.c, s1);
        String s2 = u00.getDisplayVersion();
        f0.add(g.d, s2);
        T0 t00 = u00.getOrganization();
        f0.add(g.e, t00);
        String s3 = u00.getInstallationUuid();
        f0.add(g.f, s3);
        String s4 = u00.getDevelopmentPlatform();
        f0.add(g.g, s4);
        String s5 = u00.getDevelopmentPlatformVersion();
        f0.add(g.h, s5);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((U0)object0), ((f)object1));
    }
}

