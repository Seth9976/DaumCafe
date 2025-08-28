package d;

import J8.j;
import J8.l;
import O.s;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.m;

public final class r implements b {
    public static final r a;
    public static final kotlinx.serialization.descriptors.r b;

    static {
        r.a = new r();
        r.b = SerialDescriptorsKt.PrimitiveSerialDescriptor("Size", m.INSTANCE);
    }

    public r() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        long v = j0.decodeLong();
        return O.r.box-impl(s.Size(Float.intBitsToFloat(((int)(v >> 0x20))), Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)))));
    }

    @Override  // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.r getDescriptor() {
        return r.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(l l0, Object object0) {
        long v = ((O.r)object0).unbox-impl();
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeLong(((long)Float.floatToRawIntBits(O.r.getWidth-impl(v))) << 0x20 | ((long)Float.floatToRawIntBits(O.r.getHeight-impl(v))) & 0xFFFFFFFFL);
    }
}

