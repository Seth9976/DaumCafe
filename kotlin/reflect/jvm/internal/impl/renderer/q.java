package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.collections.T0;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class q {
    public static final q INSTANCE;
    public static final Set a;

    static {
        q.INSTANCE = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
        q.a = T0.setOf(new d[]{new d("kotlin.internal.NoInfer"), new d("kotlin.internal.Exact")});
    }

    public final Set getInternalAnnotationsForResolve() {
        return q.a;
    }
}

