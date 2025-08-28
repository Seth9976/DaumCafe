package k8;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class j0 implements w {
    public ProtoBuf.Visibility findValueByNumber(int v) {
        return ProtoBuf.Visibility.valueOf(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.w
    public v findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

