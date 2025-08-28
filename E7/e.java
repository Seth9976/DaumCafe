package e7;

import com.squareup.moshi.y0;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

public final class e implements WildcardType {
    public final Type b;
    public final Type c;

    public e(Type[] arr_type, Type[] arr_type1) {
        super();
        if(arr_type1.length > 1 || arr_type.length != 1) {
            throw new IllegalArgumentException();
        }
        if(arr_type1.length == 1) {
            arr_type1[0].getClass();
            f.a(arr_type1[0]);
            Class class0 = Object.class;
            if(arr_type[0] != class0) {
                throw new IllegalArgumentException();
            }
            this.c = f.canonicalize(arr_type1[0]);
            this.b = class0;
            return;
        }
        arr_type[0].getClass();
        f.a(arr_type[0]);
        this.c = null;
        this.b = f.canonicalize(arr_type[0]);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof WildcardType && y0.equals(this, ((WildcardType)object0));
    }

    @Override
    public Type[] getLowerBounds() {
        return this.c == null ? f.EMPTY_TYPE_ARRAY : new Type[]{this.c};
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
            return "? super " + f.c(type0);
        }
        return this.b == Object.class ? "?" : "? extends " + f.c(this.b);
    }
}

