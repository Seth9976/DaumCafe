package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class p implements e {
    public static final p a;
    public static final d b;
    public static final d c;
    public static final d d;

    static {
        p.a = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        p.b = d.of("name");
        p.c = d.of("importance");
        p.d = d.of("frames");
    }

    public void encode(j1 j10, f f0) {
        String s = j10.getName();
        f0.add(p.b, s);
        int v = j10.getImportance();
        f0.add(p.c, v);
        List list0 = j10.getFrames();
        f0.add(p.d, list0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((j1)object0), ((f)object1));
    }
}

