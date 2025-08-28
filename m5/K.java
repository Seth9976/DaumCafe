package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class k implements e {
    public static final k a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;

    static {
        k.a = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        k.b = d.of("execution");
        k.c = d.of("customAttributes");
        k.d = d.of("internalKeys");
        k.e = d.of("background");
        k.f = d.of("currentProcessDetails");
        k.g = d.of("appProcessDetails");
        k.h = d.of("uiOrientation");
    }

    public void encode(n1 n10, f f0) {
        k1 k10 = n10.getExecution();
        f0.add(k.b, k10);
        List list0 = n10.getCustomAttributes();
        f0.add(k.c, list0);
        List list1 = n10.getInternalKeys();
        f0.add(k.d, list1);
        Boolean boolean0 = n10.getBackground();
        f0.add(k.e, boolean0);
        m1 m10 = n10.getCurrentProcessDetails();
        f0.add(k.f, m10);
        List list2 = n10.getAppProcessDetails();
        f0.add(k.g, list2);
        int v = n10.getUiOrientation();
        f0.add(k.h, v);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((n1)object0), ((f)object1));
    }
}

