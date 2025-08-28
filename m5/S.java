package M5;

import V5.d;
import V5.e;
import V5.f;

public final class s implements e {
    public static final s a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;

    static {
        s.a = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        s.b = d.of("batteryLevel");
        s.c = d.of("batteryVelocity");
        s.d = d.of("proximityOn");
        s.e = d.of("orientation");
        s.f = d.of("ramUsed");
        s.g = d.of("diskUsed");
    }

    public void encode(q1 q10, f f0) {
        Double double0 = q10.getBatteryLevel();
        f0.add(s.b, double0);
        int v = q10.getBatteryVelocity();
        f0.add(s.c, v);
        boolean z = q10.isProximityOn();
        f0.add(s.d, z);
        int v1 = q10.getOrientation();
        f0.add(s.e, v1);
        long v2 = q10.getRamUsed();
        f0.add(s.f, v2);
        long v3 = q10.getDiskUsed();
        f0.add(s.g, v3);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((q1)object0), ((f)object1));
    }
}

