package Tb;

import J8.j;
import J8.l;
import java.time.LocalDate;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.descriptors.r;

public final class k implements b {
    public static final int $stable = 8;
    public final r a;

    public k() {
        super();
        this.a = SerialDescriptorsKt.PrimitiveSerialDescriptor("LocalDate", o.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public LocalDate deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        LocalDate localDate0 = LocalDate.parse(j0.decodeString());
        A.checkNotNullExpressionValue(localDate0, "parse(...)");
        return localDate0;
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((LocalDate)object0));
    }

    public void serialize(l l0, LocalDate localDate0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(localDate0, "value");
        String s = localDate0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        l0.encodeString(s);
    }
}

