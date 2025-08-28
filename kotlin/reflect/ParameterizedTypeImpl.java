package kotlin.reflect;

import U7.l;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class ParameterizedTypeImpl implements ParameterizedType, F {
    public final Class b;
    public final Type c;
    public final Type[] d;

    public ParameterizedTypeImpl(Class class0, Type type0, List list0) {
        A.checkNotNullParameter(class0, "rawType");
        A.checkNotNullParameter(list0, "typeArguments");
        super();
        this.b = class0;
        this.c = type0;
        this.d = (Type[])list0.toArray(new Type[0]);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof ParameterizedType) {
            Type type0 = ((ParameterizedType)object0).getRawType();
            if(A.areEqual(this.b, type0)) {
                Type type1 = ((ParameterizedType)object0).getOwnerType();
                return A.areEqual(this.c, type1) && Arrays.equals(this.getActualTypeArguments(), ((ParameterizedType)object0).getActualTypeArguments());
            }
        }
        return false;
    }

    @Override
    public Type[] getActualTypeArguments() {
        return this.d;
    }

    @Override
    public Type getOwnerType() {
        return this.c;
    }

    @Override
    public Type getRawType() {
        return this.b;
    }

    @Override  // kotlin.reflect.F
    public String getTypeName() {
        StringBuilder stringBuilder0 = new StringBuilder();
        Class class0 = this.b;
        Type type0 = this.c;
        if(type0 == null) {
            stringBuilder0.append(I.access$typeToString(class0));
        }
        else {
            stringBuilder0.append(I.access$typeToString(type0));
            stringBuilder0.append("$");
            stringBuilder0.append(class0.getSimpleName());
        }
        Type[] arr_type = this.d;
        if(arr_type.length != 0) {
            b0.joinTo$default(arr_type, stringBuilder0, null, "<", ">", 0, null, kotlin.reflect.ParameterizedTypeImpl.getTypeName.1.1.INSTANCE, 50, null);
        }
        return stringBuilder0.toString();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.reflect.ParameterizedTypeImpl.getTypeName.1.1 extends FunctionReferenceImpl implements l {
            public static final kotlin.reflect.ParameterizedTypeImpl.getTypeName.1.1 INSTANCE;

            static {
                kotlin.reflect.ParameterizedTypeImpl.getTypeName.1.1.INSTANCE = new kotlin.reflect.ParameterizedTypeImpl.getTypeName.1.1();
            }

            public kotlin.reflect.ParameterizedTypeImpl.getTypeName.1.1() {
                super(1, I.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Type)object0));
            }

            public final String invoke(Type type0) {
                A.checkNotNullParameter(type0, "p0");
                return I.access$typeToString(type0);
            }
        }

    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        return this.c == null ? v ^ Arrays.hashCode(this.getActualTypeArguments()) : v ^ this.c.hashCode() ^ Arrays.hashCode(this.getActualTypeArguments());
    }

    @Override
    public String toString() {
        return this.getTypeName();
    }
}

