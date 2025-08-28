package retrofit2;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public final class j0 implements GenericArrayType {
    public final Type b;

    public j0(Type type0) {
        super();
        this.b = type0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof GenericArrayType && m0.c(this, ((GenericArrayType)object0));
    }

    @Override
    public Type getGenericComponentType() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return m0.o(this.b) + "[]";
    }
}

