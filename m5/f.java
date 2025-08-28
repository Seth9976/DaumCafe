package M5;

import V5.d;
import V5.e;

public final class f implements e {
    public static final f a;
    public static final d b;
    public static final d c;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.b = d.of("filename");
        f.c = d.of("contents");
    }

    public void encode(P0 p00, V5.f f0) {
        String s = p00.getFilename();
        f0.add(f.b, s);
        byte[] arr_b = p00.getContents();
        f0.add(f.c, arr_b);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((P0)object0), ((V5.f)object1));
    }
}

