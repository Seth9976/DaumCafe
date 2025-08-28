package d;

import J8.j;
import J8.l;
import g0.B;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.m;
import kotlinx.serialization.descriptors.r;

public final class c implements b {
    public static final c a;
    public static final r b;

    static {
        c.a = new c();
        c.b = SerialDescriptorsKt.PrimitiveSerialDescriptor("IntSize", m.INSTANCE);
    }

    public c() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        long v = j0.decodeLong();
        return g0.A.box-impl(B.IntSize(((int)(v >> 0x20)), ((int)(v & 0xFFFFFFFFL))));
    }

    @Override  // kotlinx.serialization.b
    public final r getDescriptor() {
        return c.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(l l0, Object object0) {
        long v = ((g0.A)object0).unbox-impl();
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeLong(((long)g0.A.getWidth-impl(v)) << 0x20 | ((long)g0.A.getHeight-impl(v)) & 0xFFFFFFFFL);
    }
}

