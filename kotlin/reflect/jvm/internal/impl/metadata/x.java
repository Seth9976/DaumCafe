package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class x implements w {
    public Level findValueByNumber(int v) {
        return Level.valueOf(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.w
    public v findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

