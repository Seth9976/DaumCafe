package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.z;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.types.T;

final class DeserializedClassDescriptor.computeValueClassRepresentation.1 extends FunctionReference implements l {
    public DeserializedClassDescriptor.computeValueClassRepresentation.1(Object object0) {
        super(1, object0);
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
    public final String getName() {
        return "simpleType";
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final g getOwner() {
        return G.getOrCreateKotlinClass(z.class);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((ProtoBuf.Type)object0));
    }

    public final T invoke(ProtoBuf.Type protoBuf$Type0) {
        A.checkNotNullParameter(protoBuf$Type0, "p0");
        return TypeDeserializer.simpleType$default(((TypeDeserializer)this.receiver), protoBuf$Type0, false, 2, null);
    }
}

