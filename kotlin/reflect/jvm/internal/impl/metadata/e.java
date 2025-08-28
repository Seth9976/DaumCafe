package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class e implements w {
    public Type findValueByNumber(int v) {
        return Type.valueOf(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.w
    public v findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

