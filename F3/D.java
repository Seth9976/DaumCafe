package f3;

import V5.e;
import V5.f;
import com.google.common.base.z;
import i3.h;

public final class d implements e {
    public static final d a;
    public static final V5.d b;
    public static final V5.d c;

    static {
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.b = z.f(1, V5.d.builder("logSource"));
        d.c = z.f(2, V5.d.builder("logEventDropped"));
    }

    public void encode(h h0, f f0) {
        f0.add(d.b, h0.getLogSource());
        f0.add(d.c, h0.getLogEventDroppedList());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((h)object0), ((f)object1));
    }
}

