package f3;

import V5.d;
import V5.e;
import com.google.common.base.z;
import i3.f;

public final class c implements e {
    public static final c a;
    public static final d b;
    public static final d c;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.b = z.f(1, d.builder("eventsDroppedCount"));
        c.c = z.f(3, d.builder("reason"));
    }

    public void encode(f f0, V5.f f1) {
        f1.add(c.b, f0.getEventsDroppedCount());
        f1.add(c.c, f0.getReason());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((f)object0), ((V5.f)object1));
    }
}

