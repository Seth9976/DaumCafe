package M5;

import V5.d;
import V5.e;
import V5.f;

public final class r implements e {
    public static final r a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;

    static {
        r.a = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        r.b = d.of("processName");
        r.c = d.of("pid");
        r.d = d.of("importance");
        r.e = d.of("defaultProcess");
    }

    public void encode(m1 m10, f f0) {
        String s = m10.getProcessName();
        f0.add(r.b, s);
        int v = m10.getPid();
        f0.add(r.c, v);
        int v1 = m10.getImportance();
        f0.add(r.d, v1);
        boolean z = m10.isDefaultProcess();
        f0.add(r.e, z);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((m1)object0), ((f)object1));
    }
}

