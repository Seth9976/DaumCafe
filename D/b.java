package d;

import I8.a;
import J8.j;
import J8.l;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public final class b implements kotlinx.serialization.b {
    public static final b a;
    public static final r b;

    static {
        b.a = new b();
        b.b = a.ListSerializer(Decoration.Companion.serializer()).getDescriptor();
    }

    public b() {
        super();
    }

    @Override  // kotlinx.serialization.b
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return D8.a.toPersistentList(((Iterable)j0.decodeSerializableValue(a.ListSerializer(Decoration.Companion.serializer()))));
    }

    @Override  // kotlinx.serialization.b
    public final r getDescriptor() {
        return b.b;
    }

    @Override  // kotlinx.serialization.b
    public final void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(((D8.l)object0), "value");
        l0.encodeSerializableValue(a.ListSerializer(Decoration.Companion.serializer()), s0.toList(((D8.l)object0)));
    }
}

