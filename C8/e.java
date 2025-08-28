package c8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;

public final class e implements f {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c8.f
    public boolean isFunctionAvailable(kotlin.reflect.jvm.internal.impl.descriptors.f f0, m0 m00) {
        A.checkNotNullParameter(f0, "classDescriptor");
        A.checkNotNullParameter(m00, "functionDescriptor");
        return !((b)m00).getAnnotations().hasAnnotation(g.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME());
    }
}

