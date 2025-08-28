package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.LazyThreadSafetyMode;
import kotlin.l;
import kotlin.n;

public final class a {
    public static final a a;
    public static final l b;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.b = n.lazy(LazyThreadSafetyMode.PUBLICATION, BuiltInsLoader.Companion.Instance.2.INSTANCE);
    }

    public final b getInstance() {
        return (b)a.b.getValue();
    }
}

