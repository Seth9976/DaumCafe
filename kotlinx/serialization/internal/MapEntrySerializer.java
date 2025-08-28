package kotlinx.serialization.internal;

import U7.l;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.C;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.a;
import kotlinx.serialization.descriptors.r;

public final class MapEntrySerializer extends V {
    public final r c;

    public MapEntrySerializer(b b0, b b1) {
        A.checkNotNullParameter(b0, "keySerializer");
        A.checkNotNullParameter(b1, "valueSerializer");
        super(b0, b1, null);
        kotlinx.serialization.internal.MapEntrySerializer.descriptor.1 mapEntrySerializer$descriptor$10 = new l(b1) {
            final b $keySerializer;
            final b $valueSerializer;

            {
                this.$keySerializer = b0;
                this.$valueSerializer = b1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                A.checkNotNullParameter(a0, "$this$buildSerialDescriptor");
                a.element$default(a0, "key", this.$keySerializer.getDescriptor(), null, false, 12, null);
                a.element$default(a0, "value", this.$valueSerializer.getDescriptor(), null, false, 12, null);
            }
        };
        this.c = SerialDescriptorsKt.buildSerialDescriptor("kotlin.collections.Map.Entry", C.INSTANCE, new r[0], mapEntrySerializer$descriptor$10);
    }

    @Override  // kotlinx.serialization.internal.V
    public r getDescriptor() {
        return this.c;
    }

    @Override  // kotlinx.serialization.internal.V
    public Object getKey(Object object0) {
        A.checkNotNullParameter(((Map.Entry)object0), "<this>");
        return ((Map.Entry)object0).getKey();
    }

    @Override  // kotlinx.serialization.internal.V
    public Object getValue(Object object0) {
        A.checkNotNullParameter(((Map.Entry)object0), "<this>");
        return ((Map.Entry)object0).getValue();
    }

    @Override  // kotlinx.serialization.internal.V
    public Object toResult(Object object0, Object object1) {
        return new e0(object0, object1);
    }
}

