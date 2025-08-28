package kotlinx.serialization;

import J8.f;
import U7.a;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.x;
import kotlinx.serialization.internal.b;

public final class SealedClassSerializer extends b {
    public final d a;
    public final List b;
    public final l c;
    public final Map d;
    public final LinkedHashMap e;

    public SealedClassSerializer(String s, d d0, d[] arr_d, kotlinx.serialization.b[] arr_b) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(arr_d, "subclasses");
        A.checkNotNullParameter(arr_b, "subclassSerializers");
        super();
        this.a = d0;
        this.b = h0.emptyList();
        kotlinx.serialization.SealedClassSerializer.descriptor.2 sealedClassSerializer$descriptor$20 = new a(this) {
            final String $serialName;

            {
                this.$serialName = s;
                SealedClassSerializer.this = sealedClassSerializer0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                kotlinx.serialization.SealedClassSerializer.descriptor.2.1 sealedClassSerializer$descriptor$2$10 = new U7.l() {
                    {
                        SealedClassSerializer.this = sealedClassSerializer0;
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
                        kotlinx.serialization.SealedClassSerializer.descriptor.2.1.elementDescriptor.1 sealedClassSerializer$descriptor$2$1$elementDescriptor$10 = new U7.l() {
                            {
                                SealedClassSerializer.this = sealedClassSerializer0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((kotlinx.serialization.descriptors.a)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(kotlinx.serialization.descriptors.a a0) {
                                A.checkNotNullParameter(a0, "$this$buildSerialDescriptor");
                                for(Object object0: SealedClassSerializer.access$getSerialName2Serializer$p(SealedClassSerializer.this).entrySet()) {
                                    kotlinx.serialization.descriptors.a.element$default(a0, ((String)((Map.Entry)object0).getKey()), ((kotlinx.serialization.b)((Map.Entry)object0).getValue()).getDescriptor(), null, false, 12, null);
                                }
                            }
                        };
                        kotlinx.serialization.descriptors.a.element$default(a0, "value", SerialDescriptorsKt.buildSerialDescriptor(("kotlinx.serialization.Sealed<" + SealedClassSerializer.this.getBaseClass().getSimpleName() + '>'), x.INSTANCE, new r[0], sealedClassSerializer$descriptor$2$1$elementDescriptor$10), null, false, 12, null);
                        a0.setAnnotations(SealedClassSerializer.access$get_annotations$p(SealedClassSerializer.this));
                    }
                };
                return SerialDescriptorsKt.buildSerialDescriptor(this.$serialName, e.INSTANCE, new r[0], sealedClassSerializer$descriptor$2$10);
            }
        };
        this.c = n.lazy(LazyThreadSafetyMode.PUBLICATION, sealedClassSerializer$descriptor$20);
        if(arr_d.length != arr_b.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + this.getBaseClass().getSimpleName() + " should be marked @Serializable");
        }
        Map map0 = G0.toMap(b0.zip(arr_d, arr_b));
        this.d = map0;
        kotlinx.serialization.e e0 = new kotlinx.serialization.e(map0.entrySet());
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        Iterator iterator0 = e0.sourceIterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = e0.keyOf(object0);
            Object object2 = linkedHashMap0.get(object1);
            if(object2 == null) {
                linkedHashMap0.containsKey(object1);
            }
            if(((Map.Entry)object2) != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of \'" + this.getBaseClass() + "\' have the same serial name \'" + ((String)object1) + "\': \'" + ((Map.Entry)object2).getKey() + "\', \'" + ((Map.Entry)object0).getKey() + '\'').toString());
            }
            linkedHashMap0.put(object1, ((Map.Entry)object0));
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object3: linkedHashMap0.entrySet()) {
            linkedHashMap1.put(((Map.Entry)object3).getKey(), ((kotlinx.serialization.b)((Map.Entry)((Map.Entry)object3).getValue()).getValue()));
        }
        this.e = linkedHashMap1;
    }

    public SealedClassSerializer(String s, d d0, d[] arr_d, kotlinx.serialization.b[] arr_b, Annotation[] arr_annotation) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(arr_d, "subclasses");
        A.checkNotNullParameter(arr_b, "subclassSerializers");
        A.checkNotNullParameter(arr_annotation, "classAnnotations");
        this(s, d0, arr_d, arr_b);
        this.b = G.asList(arr_annotation);
    }

    public static final Map access$getSerialName2Serializer$p(SealedClassSerializer sealedClassSerializer0) {
        return sealedClassSerializer0.e;
    }

    public static final List access$get_annotations$p(SealedClassSerializer sealedClassSerializer0) {
        return sealedClassSerializer0.b;
    }

    @Override  // kotlinx.serialization.internal.b
    public kotlinx.serialization.a findPolymorphicSerializerOrNull(f f0, String s) {
        A.checkNotNullParameter(f0, "decoder");
        kotlinx.serialization.b b0 = (kotlinx.serialization.b)this.e.get(s);
        return b0 != null ? b0 : super.findPolymorphicSerializerOrNull(f0, s);
    }

    @Override  // kotlinx.serialization.internal.b
    public h findPolymorphicSerializerOrNull(J8.l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(object0, "value");
        d d0 = kotlin.jvm.internal.G.getOrCreateKotlinClass(object0.getClass());
        kotlinx.serialization.b b0 = (kotlinx.serialization.b)this.d.get(d0);
        if(b0 != null) {
            return b0 == null ? null : b0;
        }
        h h0 = super.findPolymorphicSerializerOrNull(l0, object0);
        return h0 == null ? null : h0;
    }

    @Override  // kotlinx.serialization.internal.b
    public d getBaseClass() {
        return this.a;
    }

    @Override  // kotlinx.serialization.internal.b
    public r getDescriptor() {
        return (r)this.c.getValue();
    }
}

