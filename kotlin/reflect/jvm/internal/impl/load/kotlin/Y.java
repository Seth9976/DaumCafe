package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.w;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import n8.n;
import v8.i;

public final class y implements w {
    public static final y INSTANCE;

    static {
        y.INSTANCE = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.w
    public L create(ProtoBuf.Type protoBuf$Type0, String s, T t0, T t1) {
        A.checkNotNullParameter(protoBuf$Type0, "proto");
        A.checkNotNullParameter(s, "flexibleId");
        A.checkNotNullParameter(t0, "lowerBound");
        A.checkNotNullParameter(t1, "upperBound");
        if(!A.areEqual(s, "kotlin.jvm.PlatformType")) {
            return i.createErrorType(ErrorTypeKind.ERROR_FLEXIBLE_TYPE, new String[]{s, t0.toString(), t1.toString()});
        }
        return protoBuf$Type0.hasExtension(n.isRaw) ? new RawTypeImpl(t0, t1) : KotlinTypeFactory.flexibleType(t0, t1);
    }
}

