package Tb;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.descriptors.r;
import net.daum.android.cafe.v5.data.model.EmptyDTO;

public final class g implements b {
    public static final int $stable = 8;
    public final r a;

    public g() {
        super();
        this.a = SerialDescriptorsKt.PrimitiveSerialDescriptor("EmptyBodySerializer", o.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public EmptyDTO deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return EmptyDTO.INSTANCE;
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((EmptyDTO)object0));
    }

    public void serialize(l l0, EmptyDTO emptyDTO0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(emptyDTO0, "value");
        l0.encodeString("");
    }
}

