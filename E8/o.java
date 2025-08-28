package e8;

import h8.a;
import h8.b;
import i8.l;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r;

public final class o implements b {
    public static final o INSTANCE;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // h8.b
    public a source(l l0) {
        A.checkNotNullParameter(l0, "javaElement");
        return new n(((r)l0));
    }
}

