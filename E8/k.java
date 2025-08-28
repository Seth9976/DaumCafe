package e8;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;

public final class k implements u {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
    public void reportCannotInferVisibility(c c0) {
        A.checkNotNullParameter(c0, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + c0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
    public void reportIncompleteHierarchy(f f0, List list0) {
        A.checkNotNullParameter(f0, "descriptor");
        A.checkNotNullParameter(list0, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + f0.getName() + ", unresolved classes " + list0);
    }
}

