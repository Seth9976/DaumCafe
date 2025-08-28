package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class s0 implements t0 {
    public static final s0 INSTANCE;

    static {
        s0.INSTANCE = new s0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.t0
    public Collection findLoopsInSupertypesAndDisconnect(x0 x00, Collection collection0, l l0, l l1) {
        A.checkNotNullParameter(x00, "currentTypeConstructor");
        A.checkNotNullParameter(collection0, "superTypes");
        A.checkNotNullParameter(l0, "neighbors");
        A.checkNotNullParameter(l1, "reportLoop");
        return collection0;
    }
}

