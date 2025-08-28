package kotlinx.serialization;

import J8.j;
import U7.l;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.a;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.x;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.modules.f;

public final class ContextualSerializer implements b {
    public final d a;
    public final b b;
    public final List c;
    public final r d;

    public ContextualSerializer(d d0) {
        A.checkNotNullParameter(d0, "serializableClass");
        this(d0, null, v0.EMPTY_SERIALIZER_ARRAY);
    }

    public ContextualSerializer(d d0, b b0, b[] arr_b) {
        A.checkNotNullParameter(d0, "serializableClass");
        A.checkNotNullParameter(arr_b, "typeArgumentsSerializers");
        super();
        this.a = d0;
        this.b = b0;
        this.c = G.asList(arr_b);
        kotlinx.serialization.ContextualSerializer.descriptor.1 contextualSerializer$descriptor$10 = new l() {
            {
                ContextualSerializer.this = contextualSerializer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                List list0;
                A.checkNotNullParameter(a0, "$this$buildSerialDescriptor");
                b b0 = ContextualSerializer.access$getFallbackSerializer$p(ContextualSerializer.this);
                if(b0 == null) {
                    list0 = null;
                }
                else {
                    r r0 = b0.getDescriptor();
                    list0 = r0 == null ? null : r0.getAnnotations();
                }
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                a0.setAnnotations(list0);
            }
        };
        this.d = kotlinx.serialization.descriptors.b.withContext(SerialDescriptorsKt.buildSerialDescriptor("kotlinx.serialization.ContextualSerializer", x.INSTANCE, new r[0], contextualSerializer$descriptor$10), d0);
    }

    public static final b access$getFallbackSerializer$p(ContextualSerializer contextualSerializer0) {
        return contextualSerializer0.b;
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        f f0 = j0.getSerializersModule();
        d d0 = this.a;
        b b0 = f0.getContextual(d0, this.c);
        if(b0 == null) {
            b0 = this.b;
            if(b0 == null) {
                s0.serializerNotRegistered(d0);
                throw new KotlinNothingValueException();
            }
        }
        return j0.decodeSerializableValue(b0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.d;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(object0, "value");
        f f0 = l0.getSerializersModule();
        d d0 = this.a;
        b b0 = f0.getContextual(d0, this.c);
        if(b0 == null) {
            b0 = this.b;
            if(b0 == null) {
                s0.serializerNotRegistered(d0);
                throw new KotlinNothingValueException();
            }
        }
        l0.encodeSerializableValue(b0, object0);
    }
}

