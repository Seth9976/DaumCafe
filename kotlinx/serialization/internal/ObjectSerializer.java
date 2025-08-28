package kotlinx.serialization.internal;

import J8.f;
import J8.j;
import U7.a;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.D;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.r;

public final class ObjectSerializer implements b {
    public final Object a;
    public final List b;
    public final l c;

    public ObjectSerializer(String s, Object object0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(object0, "objectInstance");
        super();
        this.a = object0;
        this.b = h0.emptyList();
        kotlinx.serialization.internal.ObjectSerializer.descriptor.2 objectSerializer$descriptor$20 = new a(this) {
            final String $serialName;

            {
                this.$serialName = s;
                ObjectSerializer.this = objectSerializer0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                kotlinx.serialization.internal.ObjectSerializer.descriptor.2.1 objectSerializer$descriptor$2$10 = new U7.l() {
                    {
                        ObjectSerializer.this = objectSerializer0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((kotlinx.serialization.descriptors.a)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(kotlinx.serialization.descriptors.a a0) {
                        A.checkNotNullParameter(a0, "$this$buildSerialDescriptor");
                        a0.setAnnotations(ObjectSerializer.access$get_annotations$p(ObjectSerializer.this));
                    }
                };
                return SerialDescriptorsKt.buildSerialDescriptor(this.$serialName, D.INSTANCE, new r[0], objectSerializer$descriptor$2$10);
            }
        };
        this.c = n.lazy(LazyThreadSafetyMode.PUBLICATION, objectSerializer$descriptor$20);
    }

    public ObjectSerializer(String s, Object object0, Annotation[] arr_annotation) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(object0, "objectInstance");
        A.checkNotNullParameter(arr_annotation, "classAnnotations");
        this(s, object0);
        this.b = G.asList(arr_annotation);
    }

    public static final List access$get_annotations$p(ObjectSerializer objectSerializer0) {
        return objectSerializer0.b;
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        r r0 = this.getDescriptor();
        f f0 = j0.beginStructure(r0);
        if(!f0.decodeSequentially()) {
            int v = f0.decodeElementIndex(this.getDescriptor());
            if(v != -1) {
                throw new SerializationException("Unexpected index " + v);
            }
        }
        f0.endStructure(r0);
        return this.a;
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return (r)this.c.getValue();
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(object0, "value");
        l0.beginStructure(this.getDescriptor()).endStructure(this.getDescriptor());
    }
}

