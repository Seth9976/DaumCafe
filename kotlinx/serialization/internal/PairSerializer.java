package kotlinx.serialization.internal;

import U7.l;
import kotlin.L;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.a;
import kotlinx.serialization.descriptors.r;

public final class PairSerializer extends V {
    public final r c;

    public PairSerializer(b b0, b b1) {
        A.checkNotNullParameter(b0, "keySerializer");
        A.checkNotNullParameter(b1, "valueSerializer");
        super(b0, b1, null);
        kotlinx.serialization.internal.PairSerializer.descriptor.1 pairSerializer$descriptor$10 = new l(b1) {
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
                A.checkNotNullParameter(a0, "$this$buildClassSerialDescriptor");
                a.element$default(a0, "first", this.$keySerializer.getDescriptor(), null, false, 12, null);
                a.element$default(a0, "second", this.$valueSerializer.getDescriptor(), null, false, 12, null);
            }
        };
        this.c = SerialDescriptorsKt.buildClassSerialDescriptor("kotlin.Pair", new r[0], pairSerializer$descriptor$10);
    }

    @Override  // kotlinx.serialization.internal.V
    public r getDescriptor() {
        return this.c;
    }

    @Override  // kotlinx.serialization.internal.V
    public Object getKey(Object object0) {
        A.checkNotNullParameter(((Pair)object0), "<this>");
        return ((Pair)object0).getFirst();
    }

    @Override  // kotlinx.serialization.internal.V
    public Object getValue(Object object0) {
        A.checkNotNullParameter(((Pair)object0), "<this>");
        return ((Pair)object0).getSecond();
    }

    @Override  // kotlinx.serialization.internal.V
    public Object toResult(Object object0, Object object1) {
        return t.to(object0, object1);
    }
}

