package M5;

import V5.d;
import V5.e;
import V5.f;

public final class u implements e {
    public static final u a;
    public static final d b;

    static {
        u.a = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        u.b = d.of("content");
    }

    public void encode(s1 s10, f f0) {
        String s = s10.getContent();
        f0.add(u.b, s);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((s1)object0), ((f)object1));
    }
}

