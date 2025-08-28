package M5;

import V5.d;
import V5.e;
import V5.f;

public final class a implements e {
    public static final a a;
    public static final d b;
    public static final d c;
    public static final d d;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.b = d.of("arch");
        a.c = d.of("libraryName");
        a.d = d.of("buildId");
    }

    public void encode(H0 h00, f f0) {
        String s = h00.getArch();
        f0.add(a.b, s);
        String s1 = h00.getLibraryName();
        f0.add(a.c, s1);
        String s2 = h00.getBuildId();
        f0.add(a.d, s2);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((H0)object0), ((f)object1));
    }
}

