package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class j implements w {
    public InvocationKind findValueByNumber(int v) {
        return InvocationKind.valueOf(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.w
    public v findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

