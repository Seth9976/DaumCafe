package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class a0 implements b0 {
    public static final a0 INSTANCE;

    static {
        a0.INSTANCE = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.b0
    public List findPackageParts(String s) {
        A.checkNotNullParameter(s, "packageFqName");
        return h0.emptyList();
    }
}

