package d8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.J0;
import kotlin.reflect.jvm.internal.impl.descriptors.M0;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;

public final class a extends N0 {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a("package", false);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/N0;-><init>(Ljava/lang/String;Z)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.N0
    public Integer compareTo(N0 n00) {
        A.checkNotNullParameter(n00, "visibility");
        if(this == n00) {
            return 0;
        }
        return M0.INSTANCE.isPrivate(n00) ? 1 : -1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.N0
    public String getInternalDisplayName() {
        return "public/*package*/";
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.N0
    public N0 normalize() {
        return J0.INSTANCE;
    }
}

