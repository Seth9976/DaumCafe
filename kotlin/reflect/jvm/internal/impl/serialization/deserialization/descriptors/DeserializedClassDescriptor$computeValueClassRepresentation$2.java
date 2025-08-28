package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.T;

final class DeserializedClassDescriptor.computeValueClassRepresentation.2 extends FunctionReference implements l {
    public DeserializedClassDescriptor.computeValueClassRepresentation.2(Object object0) {
        super(1, object0);
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
    public final String getName() {
        return "getValueClassPropertyType";
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final g getOwner() {
        return G.getOrCreateKotlinClass(DeserializedClassDescriptor.class);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }

    public final T invoke(i i0) {
        A.checkNotNullParameter(i0, "p0");
        return DeserializedClassDescriptor.access$getValueClassPropertyType(((DeserializedClassDescriptor)this.receiver), i0);
    }
}

