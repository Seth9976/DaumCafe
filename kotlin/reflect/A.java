package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.A;

public final class a implements GenericArrayType, F {
    public final Type b;

    public a(Type type0) {
        A.checkNotNullParameter(type0, "elementType");
        super();
        this.b = type0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof GenericArrayType && A.areEqual(this.getGenericComponentType(), ((GenericArrayType)object0).getGenericComponentType());
    }

    @Override
    public Type getGenericComponentType() {
        return this.b;
    }

    @Override  // kotlin.reflect.F
    public String getTypeName() {
        return I.access$typeToString(this.b) + "[]";
    }

    @Override
    public int hashCode() {
        return this.getGenericComponentType().hashCode();
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}

