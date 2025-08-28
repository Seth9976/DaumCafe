package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;

public interface m {
    public static final l Companion;

    static {
        m.Companion = l.a;
    }

    Pair deserializeContractFromFunction(ProtoBuf.Function arg1, L arg2, m8.l arg3, TypeDeserializer arg4);
}

