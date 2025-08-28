package d;

import J8.j;
import J8.l;
import androidx.compose.ui.graphics.b0;
import kotlin.D;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.m;
import kotlinx.serialization.descriptors.r;

public final class a implements b {
    public static final a a;
    public static final r b;

    static {
        a.a = new a();
        a.b = SerialDescriptorsKt.PrimitiveSerialDescriptor("Color", m.INSTANCE);
    }

    public a() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return b0.box-impl(b0.constructor-impl(D.constructor-impl(j0.decodeLong())));
    }

    @Override  // kotlinx.serialization.b
    public final r getDescriptor() {
        return a.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeLong(((b0)object0).unbox-impl());
    }
}

