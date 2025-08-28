package e3;

import V5.e;
import V5.f;
import java.util.List;

public final class d implements e {
    public static final d a;
    public static final V5.d b;

    static {
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.b = V5.d.of("logRequest");
    }

    public void encode(v v0, f f0) {
        List list0 = v0.getLogRequests();
        f0.add(d.b, list0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((v)object0), ((f)object1));
    }
}

