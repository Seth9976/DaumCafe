package kotlinx.serialization;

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
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.x;
import kotlinx.serialization.internal.b;

public final class PolymorphicSerializer extends b {
    public final d a;
    public final List b;
    public final l c;

    public PolymorphicSerializer(d d0) {
        A.checkNotNullParameter(d0, "baseClass");
        super();
        this.a = d0;
        this.b = h0.emptyList();
        kotlinx.serialization.PolymorphicSerializer.descriptor.2 polymorphicSerializer$descriptor$20 = new a() {
            {
                PolymorphicSerializer.this = polymorphicSerializer0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                kotlinx.serialization.PolymorphicSerializer.descriptor.2.1 polymorphicSerializer$descriptor$2$10 = new U7.l() {
                    {
                        PolymorphicSerializer.this = polymorphicSerializer0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((kotlinx.serialization.descriptors.a)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(kotlinx.serialization.descriptors.a a0) {
                        A.checkNotNullParameter(a0, "$this$buildSerialDescriptor");
                        kotlinx.serialization.descriptors.a.element$default(a0, "type", I8.a.serializer(kotlin.jvm.internal.L.INSTANCE).getDescriptor(), null, false, 12, null);
                        kotlinx.serialization.descriptors.a.element$default(a0, "value", SerialDescriptorsKt.buildSerialDescriptor$default(("kotlinx.serialization.Polymorphic<" + PolymorphicSerializer.this.getBaseClass().getSimpleName() + '>'), x.INSTANCE, new r[0], null, 8, null), null, false, 12, null);
                        a0.setAnnotations(PolymorphicSerializer.access$get_annotations$p(PolymorphicSerializer.this));
                    }
                };
                return kotlinx.serialization.descriptors.b.withContext(SerialDescriptorsKt.buildSerialDescriptor("kotlinx.serialization.Polymorphic", kotlinx.serialization.descriptors.d.INSTANCE, new r[0], polymorphicSerializer$descriptor$2$10), PolymorphicSerializer.this.getBaseClass());
            }
        };
        this.c = n.lazy(LazyThreadSafetyMode.PUBLICATION, polymorphicSerializer$descriptor$20);
    }

    public PolymorphicSerializer(d d0, Annotation[] arr_annotation) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(arr_annotation, "classAnnotations");
        this(d0);
        this.b = G.asList(arr_annotation);
    }

    public static final List access$get_annotations$p(PolymorphicSerializer polymorphicSerializer0) {
        return polymorphicSerializer0.b;
    }

    @Override  // kotlinx.serialization.internal.b
    public d getBaseClass() {
        return this.a;
    }

    @Override  // kotlinx.serialization.internal.b
    public r getDescriptor() {
        return (r)this.c.getValue();
    }

    @Override
    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.getBaseClass() + ')';
    }
}

