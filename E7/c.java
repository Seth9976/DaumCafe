package e7;

import com.squareup.moshi.y0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public final class c implements GenericArrayType {
    public final Type b;

    public c(Type type0) {
        super();
        this.b = f.canonicalize(type0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof GenericArrayType && y0.equals(this, ((GenericArrayType)object0));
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
        return f.c(this.b) + "[]";
    }
}

