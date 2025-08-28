package d;

import D8.a;
import D8.e;
import J8.j;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.u;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.descriptors.r;

public final class l implements b {
    public static final l a;
    public static final r b;

    static {
        l.a = new l();
        l.b = SerialDescriptorsKt.PrimitiveSerialDescriptor("MatrixValues", o.INSTANCE);
    }

    public l() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return MatrixValues.box-impl(MatrixValues.constructor-impl(a.toPersistentList(((Iterable)j0.decodeSerializableValue(I8.a.ListSerializer(I8.a.serializer(u.INSTANCE)))))));
    }

    @Override  // kotlinx.serialization.b
    public final r getDescriptor() {
        return l.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(J8.l l0, Object object0) {
        e e0 = ((MatrixValues)object0).unbox-impl();
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(e0, "value");
        l0.encodeSerializableValue(I8.a.ListSerializer(I8.a.serializer(u.INSTANCE)), MatrixValues.box-impl(e0));
    }
}

