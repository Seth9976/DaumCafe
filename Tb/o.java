package Tb;

import J8.j;
import J8.l;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.r;

public final class o implements b {
    public static final int $stable = 8;
    public final r a;

    public o() {
        super();
        this.a = SerialDescriptorsKt.PrimitiveSerialDescriptor("OffsetDateTime", kotlinx.serialization.descriptors.o.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public OffsetDateTime deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        OffsetDateTime offsetDateTime0 = OffsetDateTime.parse(j0.decodeString());
        A.checkNotNullExpressionValue(offsetDateTime0, "parse(...)");
        return offsetDateTime0;
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((OffsetDateTime)object0));
    }

    public void serialize(l l0, OffsetDateTime offsetDateTime0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(offsetDateTime0, "value");
        String s = offsetDateTime0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        l0.encodeString(s);
    }
}

