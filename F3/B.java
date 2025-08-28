package f3;

import V5.d;
import V5.e;
import V5.f;
import com.google.common.base.z;
import i3.j;

public final class b implements e {
    public static final b a;
    public static final d b;

    static {
        b.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        b.b = z.f(1, d.builder("storageMetrics"));
    }

    public void encode(i3.d d0, f f0) {
        j j0 = d0.getStorageMetricsInternal();
        f0.add(b.b, j0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((i3.d)object0), ((f)object1));
    }
}

