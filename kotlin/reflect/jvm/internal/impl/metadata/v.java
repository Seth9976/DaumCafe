package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class v implements w {
    public Variance findValueByNumber(int v) {
        return Variance.valueOf(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.w
    public kotlin.reflect.jvm.internal.impl.protobuf.v findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

