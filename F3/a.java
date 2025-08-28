package f3;

import V5.d;
import V5.e;
import V5.f;
import com.google.common.base.z;
import i3.b;

public final class a implements e {
    public static final a a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.b = z.f(1, d.builder("window"));
        a.c = z.f(2, d.builder("logSourceMetrics"));
        a.d = z.f(3, d.builder("globalMetrics"));
        a.e = z.f(4, d.builder("appNamespace"));
    }

    public void encode(b b0, f f0) {
        f0.add(a.b, b0.getWindowInternal());
        f0.add(a.c, b0.getLogSourceMetricsList());
        f0.add(a.d, b0.getGlobalMetricsInternal());
        f0.add(a.e, b0.getAppNamespace());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((b)object0), ((f)object1));
    }
}

