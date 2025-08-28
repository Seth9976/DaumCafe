package retrofit2;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

public final class l0 implements WildcardType {
    public final Type b;
    public final Type c;

    public l0(Type[] arr_type, Type[] arr_type1) {
        super();
        if(arr_type1.length > 1 || arr_type.length != 1) {
            throw new IllegalArgumentException();
        }
        if(arr_type1.length == 1) {
            arr_type1[0].getClass();
            m0.b(arr_type1[0]);
            Class class0 = Object.class;
            if(arr_type[0] != class0) {
                throw new IllegalArgumentException();
            }
            this.c = arr_type1[0];
            this.b = class0;
            return;
        }
        arr_type[0].getClass();
        m0.b(arr_type[0]);
        this.c = null;
        this.b = arr_type[0];
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof WildcardType && m0.c(this, ((WildcardType)object0));
    }

    @Override
    public Type[] getLowerBounds() {
        return this.c == null ? m0.a : new Type[]{this.c};
    }

    @Override
    public Type[] getUpperBounds() {
        return new Type[]{this.b};
    }

    @Override
    public int hashCode() {
        return this.c == null ? 1 ^ this.b.hashCode() + 0x1F : this.c.hashCode() + 0x1F ^ this.b.hashCode() + 0x1F;
    }

    @Override
    public String toString() {
        Type type0 = this.c;
        if(type0 != null) {
            return "? super " + m0.o(type0);
        }
        return this.b == Object.class ? "?" : "? extends " + m0.o(this.b);
    }
}

