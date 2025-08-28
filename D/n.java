package d;

import J8.j;
import J8.l;
import O.i;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.m;
import kotlinx.serialization.descriptors.r;

public final class n implements b {
    public static final n a;
    public static final r b;

    static {
        n.a = new n();
        n.b = SerialDescriptorsKt.PrimitiveSerialDescriptor("Offset", m.INSTANCE);
    }

    public n() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        long v = j0.decodeLong();
        return i.box-impl(O.j.Offset(Float.intBitsToFloat(((int)(v >> 0x20))), Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)))));
    }

    @Override  // kotlinx.serialization.b
    public final r getDescriptor() {
        return n.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(l l0, Object object0) {
        long v = ((i)object0).unbox-impl();
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeLong(((long)Float.floatToRawIntBits(i.getX-impl(v))) << 0x20 | ((long)Float.floatToRawIntBits(i.getY-impl(v))) & 0xFFFFFFFFL);
    }
}

