package M5;

import V5.d;
import V5.e;
import V5.f;

public final class l implements e {
    public static final l a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final d e;

    static {
        l.a = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        l.b = d.of("baseAddress");
        l.c = d.of("size");
        l.d = d.of("name");
        l.e = d.of("uuid");
    }

    public void encode(a1 a10, f f0) {
        long v = a10.getBaseAddress();
        f0.add(l.b, v);
        long v1 = a10.getSize();
        f0.add(l.c, v1);
        String s = a10.getName();
        f0.add(l.d, s);
        byte[] arr_b = a10.getUuidUtf8Bytes();
        f0.add(l.e, arr_b);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((a1)object0), ((f)object1));
    }
}

