package e3;

import V5.d;
import V5.e;

public final class f implements e {
    public static final f a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.b = d.of("eventTimeMs");
        f.c = d.of("eventCode");
        f.d = d.of("eventUptimeMs");
        f.e = d.of("sourceExtension");
        f.f = d.of("sourceExtensionJsonProto3");
        f.g = d.of("timezoneOffsetSeconds");
        f.h = d.of("networkConnectionInfo");
    }

    public void encode(z z0, V5.f f0) {
        long v = z0.getEventTimeMs();
        f0.add(f.b, v);
        Integer integer0 = z0.getEventCode();
        f0.add(f.c, integer0);
        long v1 = z0.getEventUptimeMs();
        f0.add(f.d, v1);
        byte[] arr_b = z0.getSourceExtension();
        f0.add(f.e, arr_b);
        String s = z0.getSourceExtensionJsonProto3();
        f0.add(f.f, s);
        long v2 = z0.getTimezoneOffsetSeconds();
        f0.add(f.g, v2);
        E e0 = z0.getNetworkConnectionInfo();
        f0.add(f.h, e0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((z)object0), ((V5.f)object1));
    }
}

