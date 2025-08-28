package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import m8.k;

final class TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.1 extends Lambda implements l {
    public TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.1(TypeDeserializer typeDeserializer0) {
        TypeDeserializer.this = typeDeserializer0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((ProtoBuf.Type)object0));
    }

    public final ProtoBuf.Type invoke(ProtoBuf.Type protoBuf$Type0) {
        A.checkNotNullParameter(protoBuf$Type0, "it");
        return k.outerType(protoBuf$Type0, TypeDeserializer.access$getC$p(TypeDeserializer.this).getTypeTable());
    }
}

