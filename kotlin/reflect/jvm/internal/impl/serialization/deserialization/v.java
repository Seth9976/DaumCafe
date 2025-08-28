package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class v implements w {
    public static final v INSTANCE;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.w
    public L create(ProtoBuf.Type protoBuf$Type0, String s, T t0, T t1) {
        A.checkNotNullParameter(protoBuf$Type0, "proto");
        A.checkNotNullParameter(s, "flexibleId");
        A.checkNotNullParameter(t0, "lowerBound");
        A.checkNotNullParameter(t1, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }
}

