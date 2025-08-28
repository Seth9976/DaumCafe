package e3;

import V5.d;
import V5.e;
import V5.f;

public final class c implements e {
    public static final c a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;
    public static final d k;
    public static final d l;
    public static final d m;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.b = d.of("sdkVersion");
        c.c = d.of("model");
        c.d = d.of("hardware");
        c.e = d.of("device");
        c.f = d.of("product");
        c.g = d.of("osBuild");
        c.h = d.of("manufacturer");
        c.i = d.of("fingerprint");
        c.j = d.of("locale");
        c.k = d.of("country");
        c.l = d.of("mccMnc");
        c.m = d.of("applicationBuild");
    }

    public void encode(b b0, f f0) {
        Integer integer0 = b0.getSdkVersion();
        f0.add(c.b, integer0);
        String s = b0.getModel();
        f0.add(c.c, s);
        String s1 = b0.getHardware();
        f0.add(c.d, s1);
        String s2 = b0.getDevice();
        f0.add(c.e, s2);
        String s3 = b0.getProduct();
        f0.add(c.f, s3);
        String s4 = b0.getOsBuild();
        f0.add(c.g, s4);
        String s5 = b0.getManufacturer();
        f0.add(c.h, s5);
        String s6 = b0.getFingerprint();
        f0.add(c.i, s6);
        String s7 = b0.getLocale();
        f0.add(c.j, s7);
        String s8 = b0.getCountry();
        f0.add(c.k, s8);
        String s9 = b0.getMccMnc();
        f0.add(c.l, s9);
        String s10 = b0.getApplicationBuild();
        f0.add(c.m, s10);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((b)object0), ((f)object1));
    }
}

