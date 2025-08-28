package M5;

import V5.d;
import V5.e;
import V5.f;
import java.util.List;

public final class x implements e {
    public static final x a;
    public static final d b;

    static {
        x.a = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        x.b = d.of("assignments");
    }

    public void encode(y1 y10, f f0) {
        List list0 = y10.getRolloutAssignments();
        f0.add(x.b, list0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((y1)object0), ((f)object1));
    }
}

