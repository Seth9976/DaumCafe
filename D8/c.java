package d8;

import kotlin.reflect.jvm.internal.impl.descriptors.J0;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;

public final class c extends N0 {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c("protected_static", true);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/N0;-><init>(Ljava/lang/String;Z)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.N0
    public String getInternalDisplayName() {
        return "protected/*protected static*/";
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.N0
    public N0 normalize() {
        return J0.INSTANCE;
    }
}

