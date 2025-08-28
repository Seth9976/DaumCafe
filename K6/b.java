package k6;

import V5.d;
import V5.e;
import V5.f;
import com.google.common.base.z;

public final class b implements e {
    public static final b a;
    public static final d b;

    static {
        b.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        b.b = z.f(1, d.builder("messagingClientEvent"));
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((l6.d)object0), ((f)object1));
    }

    public void encode(l6.d d0, f f0) {
        l6.b b0 = d0.getMessagingClientEventInternal();
        f0.add(b.b, b0);
    }
}

