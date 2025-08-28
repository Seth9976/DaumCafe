package e3;

import V5.d;
import V5.e;
import V5.f;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

public final class g implements e {
    public static final g a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.b = d.of("requestTimeMs");
        g.c = d.of("requestUptimeMs");
        g.d = d.of("clientInfo");
        g.e = d.of("logSource");
        g.f = d.of("logSourceName");
        g.g = d.of("logEvent");
        g.h = d.of("qosTier");
    }

    public void encode(B b0, f f0) {
        long v = b0.getRequestTimeMs();
        f0.add(g.b, v);
        long v1 = b0.getRequestUptimeMs();
        f0.add(g.c, v1);
        x x0 = b0.getClientInfo();
        f0.add(g.d, x0);
        Integer integer0 = b0.getLogSource();
        f0.add(g.e, integer0);
        String s = b0.getLogSourceName();
        f0.add(g.f, s);
        List list0 = b0.getLogEvents();
        f0.add(g.g, list0);
        QosTier qosTier0 = b0.getQosTier();
        f0.add(g.h, qosTier0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((B)object0), ((f)object1));
    }
}

