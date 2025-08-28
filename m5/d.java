package M5;

import V5.e;
import V5.f;

public final class d implements e {
    public static final d a;
    public static final V5.d b;
    public static final V5.d c;
    public static final V5.d d;
    public static final V5.d e;
    public static final V5.d f;
    public static final V5.d g;
    public static final V5.d h;
    public static final V5.d i;
    public static final V5.d j;
    public static final V5.d k;
    public static final V5.d l;

    static {
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.b = V5.d.of("sdkVersion");
        d.c = V5.d.of("gmpAppId");
        d.d = V5.d.of("platform");
        d.e = V5.d.of("installationUuid");
        d.f = V5.d.of("firebaseInstallationId");
        d.g = V5.d.of("appQualitySessionId");
        d.h = V5.d.of("buildVersion");
        d.i = V5.d.of("displayVersion");
        d.j = V5.d.of("session");
        d.k = V5.d.of("ndkPayload");
        d.l = V5.d.of("appExitInfo");
    }

    public void encode(F1 f10, f f0) {
        String s = f10.getSdkVersion();
        f0.add(d.b, s);
        String s1 = f10.getGmpAppId();
        f0.add(d.c, s1);
        int v = f10.getPlatform();
        f0.add(d.d, v);
        String s2 = f10.getInstallationUuid();
        f0.add(d.e, s2);
        String s3 = f10.getFirebaseInstallationId();
        f0.add(d.f, s3);
        String s4 = f10.getAppQualitySessionId();
        f0.add(d.g, s4);
        String s5 = f10.getBuildVersion();
        f0.add(d.h, s5);
        String s6 = f10.getDisplayVersion();
        f0.add(d.i, s6);
        E1 e10 = f10.getSession();
        f0.add(d.j, e10);
        Q0 q00 = f10.getNdkPayload();
        f0.add(d.k, q00);
        J0 j00 = f10.getAppExitInfo();
        f0.add(d.l, j00);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((F1)object0), ((f)object1));
    }
}

