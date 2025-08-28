package e7;

import com.squareup.moshi.y0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

public final class d implements ParameterizedType {
    public final Type b;
    public final Type c;
    public final Type[] typeArguments;

    public d(Type type0, Type type1, Type[] arr_type) {
        super();
        if(type1 instanceof Class) {
            Class class0 = ((Class)type1).getEnclosingClass();
            if(type0 != null) {
                if(class0 == null || y0.getRawType(type0) != class0) {
                    throw new IllegalArgumentException("unexpected owner type for " + type1 + ": " + type0);
                }
            }
            else if(class0 != null) {
                throw new IllegalArgumentException("unexpected owner type for " + type1 + ": null");
            }
        }
        this.b = type0 == null ? null : f.canonicalize(type0);
        this.c = f.canonicalize(type1);
        this.typeArguments = (Type[])arr_type.clone();
        for(int v = 0; true; ++v) {
            Type[] arr_type1 = this.typeArguments;
            if(v >= arr_type1.length) {
                break;
            }
            arr_type1[v].getClass();
            f.a(this.typeArguments[v]);
            this.typeArguments[v] = f.canonicalize(this.typeArguments[v]);
        }
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof ParameterizedType && y0.equals(this, ((ParameterizedType)object0));
    }

    @Override
    public Type[] getActualTypeArguments() {
        return (Type[])this.typeArguments.clone();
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
        int v = Arrays.hashCode(this.typeArguments);
        int v1 = this.c.hashCode();
        return this.b == null ? v ^ v1 : v ^ v1 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder((this.typeArguments.length + 1) * 30);
        stringBuilder0.append(f.c(this.c));
        if(this.typeArguments.length == 0) {
            return stringBuilder0.toString();
        }
        stringBuilder0.append("<");
        stringBuilder0.append(f.c(this.typeArguments[0]));
        for(int v = 1; v < this.typeArguments.length; ++v) {
            stringBuilder0.append(", ");
            stringBuilder0.append(f.c(this.typeArguments[v]));
        }
        stringBuilder0.append(">");
        return stringBuilder0.toString();
    }
}

