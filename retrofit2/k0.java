package retrofit2;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

public final class k0 implements ParameterizedType {
    public final Type b;
    public final Type c;
    public final Type[] d;

    public k0(Type type0, Type type1, Type[] arr_type) {
        int v = 1;
        super();
        if(type1 instanceof Class) {
            if(((Class)type1).getEnclosingClass() != null) {
                v = 0;
            }
            if((type0 == null ? 1 : 0) != v) {
                throw new IllegalArgumentException();
            }
        }
        for(int v1 = 0; v1 < arr_type.length; ++v1) {
            Type type2 = arr_type[v1];
            Objects.requireNonNull(type2, "typeArgument == null");
            m0.b(type2);
        }
        this.b = type0;
        this.c = type1;
        this.d = (Type[])arr_type.clone();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof ParameterizedType && m0.c(this, ((ParameterizedType)object0));
    }

    @Override
    public Type[] getActualTypeArguments() {
        return (Type[])this.d.clone();
    }

    @Override
    public Type getOwnerType() {
        return this.b;
    }

    @Override
    public Type getRawType() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.d);
        int v1 = this.c.hashCode();
        return this.b == null ? v ^ v1 : v ^ v1 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        Type[] arr_type = this.d;
        Type type0 = this.c;
        if(arr_type.length == 0) {
            return m0.o(type0);
        }
        StringBuilder stringBuilder0 = new StringBuilder((arr_type.length + 1) * 30);
        stringBuilder0.append(m0.o(type0));
        stringBuilder0.append("<");
        stringBuilder0.append(m0.o(arr_type[0]));
        for(int v = 1; v < arr_type.length; ++v) {
            stringBuilder0.append(", ");
            stringBuilder0.append(m0.o(arr_type[v]));
        }
        stringBuilder0.append(">");
        return stringBuilder0.toString();
    }
}

