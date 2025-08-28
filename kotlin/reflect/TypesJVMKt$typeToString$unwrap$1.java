package kotlin.reflect;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class TypesJVMKt.typeToString.unwrap.1 extends FunctionReferenceImpl implements l {
    public static final TypesJVMKt.typeToString.unwrap.1 INSTANCE;

    static {
        TypesJVMKt.typeToString.unwrap.1.INSTANCE = new TypesJVMKt.typeToString.unwrap.1();
    }

    public TypesJVMKt.typeToString.unwrap.1() {
        super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
    }

    public final Class invoke(Class class0) {
        A.checkNotNullParameter(class0, "p0");
        return class0.getComponentType();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Class)object0));
    }
}

