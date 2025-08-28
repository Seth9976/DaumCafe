package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.f;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.Variance;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.H;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.q;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.L;
import m8.k;

public final class DeserializedTypeParameterDescriptor extends f {
    public final q l;
    public final ProtoBuf.TypeParameter m;
    public final b n;

    public DeserializedTypeParameterDescriptor(q q0, ProtoBuf.TypeParameter protoBuf$TypeParameter0, int v) {
        A.checkNotNullParameter(q0, "c");
        A.checkNotNullParameter(protoBuf$TypeParameter0, "proto");
        E e0 = q0.getStorageManager();
        i i0 = B.getName(q0.getNameResolver(), protoBuf$TypeParameter0.getName());
        Variance protoBuf$TypeParameter$Variance0 = protoBuf$TypeParameter0.getVariance();
        A.checkNotNullExpressionValue(protoBuf$TypeParameter$Variance0, "proto.variance");
        kotlin.reflect.jvm.internal.impl.types.Variance variance0 = H.INSTANCE.variance(protoBuf$TypeParameter$Variance0);
        super(e0, q0.getContainingDeclaration(), kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0, variance0, protoBuf$TypeParameter0.getReified(), v, o0.NO_SOURCE, s0.INSTANCE);
        this.l = q0;
        this.m = protoBuf$TypeParameter0;
        this.n = new b(q0.getStorageManager(), new a() {
            {
                DeserializedTypeParameterDescriptor.this = deserializedTypeParameterDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return kotlin.collections.s0.toList(DeserializedTypeParameterDescriptor.access$getC$p(DeserializedTypeParameterDescriptor.this).getComponents().getAnnotationAndConstantLoader().loadTypeParameterAnnotations(DeserializedTypeParameterDescriptor.this.getProto(), DeserializedTypeParameterDescriptor.access$getC$p(DeserializedTypeParameterDescriptor.this).getNameResolver()));
            }
        });
    }

    public static final q access$getC$p(DeserializedTypeParameterDescriptor deserializedTypeParameterDescriptor0) {
        return deserializedTypeParameterDescriptor0.l;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public final List c() {
        q q0 = this.l;
        List list0 = k.upperBounds(this.m, q0.getTypeTable());
        if(list0.isEmpty()) {
            return f0.listOf(DescriptorUtilsKt.getBuiltIns(this).getDefaultBound());
        }
        TypeDeserializer typeDeserializer0 = q0.getTypeDeserializer();
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(typeDeserializer0.type(((ProtoBuf.Type)object0)));
        }
        return list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0, kotlin.reflect.jvm.internal.impl.descriptors.n, kotlin.reflect.jvm.internal.impl.descriptors.annotations.b, kotlin.reflect.jvm.internal.impl.descriptors.m
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations() {
        return this.getAnnotations();
    }

    public b getAnnotations() {
        return this.n;
    }

    public final ProtoBuf.TypeParameter getProto() {
        return this.m;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public void reportSupertypeLoopError(L l0) {
        A.checkNotNullParameter(l0, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}

