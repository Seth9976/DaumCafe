package k8;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

public final class y implements w {
    public ProtoBuf.MemberKind findValueByNumber(int v) {
        return ProtoBuf.MemberKind.valueOf(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.w
    public v findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

