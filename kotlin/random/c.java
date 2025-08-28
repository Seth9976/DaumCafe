package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.A;

public final class c extends a {
    public final b b;

    public c() {
        super();
        this.b = new b();  // 初始化器: Ljava/lang/ThreadLocal;-><init>()V
    }

    @Override  // kotlin.random.a
    public Random getImpl() {
        Object object0 = this.b.get();
        A.checkNotNullExpressionValue(object0, "get(...)");
        return (Random)object0;
    }
}

