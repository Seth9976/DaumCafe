package M5;

import V5.d;
import V5.e;
import V5.f;

public final class i implements e {
    public static final i a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;

    static {
        i.a = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.b = d.of("arch");
        i.c = d.of("model");
        i.d = d.of("cores");
        i.e = d.of("ram");
        i.f = d.of("diskSpace");
        i.g = d.of("simulator");
        i.h = d.of("state");
        i.i = d.of("manufacturer");
        i.j = d.of("modelClass");
    }

    public void encode(X0 x00, f f0) {
        int v = x00.getArch();
        f0.add(i.b, v);
        String s = x00.getModel();
        f0.add(i.c, s);
        int v1 = x00.getCores();
        f0.add(i.d, v1);
        long v2 = x00.getRam();
        f0.add(i.e, v2);
        long v3 = x00.getDiskSpace();
        f0.add(i.f, v3);
        boolean z = x00.isSimulator();
        f0.add(i.g, z);
        int v4 = x00.getState();
        f0.add(i.h, v4);
        String s1 = x00.getManufacturer();
        f0.add(i.i, s1);
        String s2 = x00.getModelClass();
        f0.add(i.j, s2);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((X0)object0), ((f)object1));
    }
}

