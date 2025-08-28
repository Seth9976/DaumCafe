package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class K implements WildcardType, F {
    public static final J Companion;
    public final Type b;
    public final Type c;
    public static final K d;

    static {
        K.Companion = new J(null);
        K.d = new K(null, null);
    }

    public K(Type type0, Type type1) {
        super();
        this.b = type0;
        this.c = type1;
    }

    public static final K access$getSTAR$cp() {
        return K.d;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof WildcardType && Arrays.equals(this.getUpperBounds(), ((WildcardType)object0).getUpperBounds()) && Arrays.equals(this.getLowerBounds(), ((WildcardType)object0).getLowerBounds());
    }

    @Override
    public Type[] getLowerBounds() {
        return this.c == null ? new Type[0] : new Type[]{this.c};
    }

    @Override  // kotlin.reflect.F
    public String getTypeName() {
        Type type0 = this.c;
        if(type0 != null) {
            return "? super " + I.access$typeToString(type0);
        }
        return this.b == null || A.areEqual(this.b, Object.class) ? "?" : "? extends " + I.access$typeToString(this.b);
    }

    @Override
    public Type[] getUpperBounds() {
        Type type0 = this.b;
        if(type0 == null) {
            type0 = Object.class;
        }
        return new Type[]{type0};
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.getUpperBounds()) ^ Arrays.hashCode(this.getLowerBounds());
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}

