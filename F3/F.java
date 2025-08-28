package f3;

import V5.d;
import V5.e;
import com.google.common.base.z;
import i3.j;

public final class f implements e {
    public static final f a;
    public static final d b;
    public static final d c;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.b = z.f(1, d.builder("currentCacheSizeBytes"));
        f.c = z.f(2, d.builder("maxCacheSizeBytes"));
    }

    public void encode(j j0, V5.f f0) {
        f0.add(f.b, j0.getCurrentCacheSizeBytes());
        f0.add(f.c, j0.getMaxCacheSizeBytes());
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((j)object0), ((V5.f)object1));
    }
}

