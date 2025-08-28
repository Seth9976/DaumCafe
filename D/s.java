package d;

import J8.j;
import androidx.compose.ui.text.style.x;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.l;
import kotlinx.serialization.descriptors.r;

public final class s implements b {
    public static final s a;
    public static final r b;

    static {
        s.a = new s();
        s.b = SerialDescriptorsKt.PrimitiveSerialDescriptor("TextAlign", l.INSTANCE);
    }

    public s() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return x.box-impl(((x)x.Companion.values().get(j0.decodeInt())).unbox-impl());
    }

    @Override  // kotlinx.serialization.b
    public final r getDescriptor() {
        return s.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(J8.l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeInt(x.Companion.values().indexOf(x.box-impl(((x)object0).unbox-impl())));
    }
}

