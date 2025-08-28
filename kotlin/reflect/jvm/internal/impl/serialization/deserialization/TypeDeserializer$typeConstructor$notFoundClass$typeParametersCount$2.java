package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;

final class TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.2 extends Lambda implements l {
    public static final TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.2 INSTANCE;

    static {
        TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.2.INSTANCE = new TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.2();
    }

    public TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.2() {
        super(1);
    }

    public final Integer invoke(ProtoBuf.Type protoBuf$Type0) {
        A.checkNotNullParameter(protoBuf$Type0, "it");
        return protoBuf$Type0.getArgumentCount();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((ProtoBuf.Type)object0));
    }
}

