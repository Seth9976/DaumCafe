package Tb;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.o;
import net.daum.android.cafe.v5.data.model.StringIdDTO;

public final class r implements b {
    public static final int $stable = 8;
    public final kotlinx.serialization.descriptors.r a;

    public r() {
        super();
        this.a = SerialDescriptorsKt.PrimitiveSerialDescriptor("StringIdSerializer", o.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public StringIdDTO deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return new StringIdDTO(j0.decodeString());
    }

    @Override  // kotlinx.serialization.b
    public kotlinx.serialization.descriptors.r getDescriptor() {
        return this.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((StringIdDTO)object0));
    }

    public void serialize(l l0, StringIdDTO stringIdDTO0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(stringIdDTO0, "value");
        l0.encodeString(stringIdDTO0.getId());
    }
}

