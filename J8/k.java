package J8;

import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public abstract class k {
    public static h beginCollection(l l0, r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return l0.beginStructure(r0);
    }

    public static void encodeNotNullMark(l l0) {
    }

    public static void encodeNullableSerializableValue(l l0, kotlinx.serialization.h h0, Object object0) {
        A.checkNotNullParameter(h0, "serializer");
        if(h0.getDescriptor().isNullable()) {
            l0.encodeSerializableValue(h0, object0);
            return;
        }
        if(object0 == null) {
            l0.encodeNull();
            return;
        }
        l0.encodeNotNullMark();
        l0.encodeSerializableValue(h0, object0);
    }

    public static void encodeSerializableValue(l l0, kotlinx.serialization.h h0, Object object0) {
        A.checkNotNullParameter(h0, "serializer");
        h0.serialize(l0, object0);
    }
}

