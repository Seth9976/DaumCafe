package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.name.c;

final class TypeDeserializer.typeConstructor.notFoundClass.classNestingLevel.1 extends FunctionReference implements l {
    public static final TypeDeserializer.typeConstructor.notFoundClass.classNestingLevel.1 INSTANCE;

    static {
        TypeDeserializer.typeConstructor.notFoundClass.classNestingLevel.1.INSTANCE = new TypeDeserializer.typeConstructor.notFoundClass.classNestingLevel.1();
    }

    public TypeDeserializer.typeConstructor.notFoundClass.classNestingLevel.1() {
        super(1);
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
    public final String getName() {
        return "getOuterClassId";
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final g getOwner() {
        return G.getOrCreateKotlinClass(c.class);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }

    public final c invoke(c c0) {
        A.checkNotNullParameter(c0, "p0");
        return c0.getOuterClassId();
    }
}

