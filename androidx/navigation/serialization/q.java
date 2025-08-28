package androidx.navigation.serialization;

import androidx.navigation.t0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.j;

public abstract class q {
    public static final Class a(r r0) {
        String s = N.replace$default(r0.getSerialName(), "?", "", false, 4, null);
        try {
            Class class0 = Class.forName(s);
            A.checkNotNullExpressionValue(class0, "forName(className)");
            return class0;
        }
        catch(ClassNotFoundException unused_ex) {
        label_4:
            if(T.contains$default(s, ".", false, 2, null)) {
                s = new Regex("(\\.+)(?!.*\\.)").replace(s, "\\$");
                try {
                    Class class1 = Class.forName(s);
                    A.checkNotNullExpressionValue(class1, "forName(className)");
                    return class1;
                }
                catch(ClassNotFoundException unused_ex) {
                    goto label_4;
                }
            }
            throw new IllegalArgumentException("Cannot find class with name \"" + r0.getSerialName() + "\". Ensure that the serialName for this argument is the default fully qualified name");
        }
    }

    public static final InternalType b(r r0) {
        String s = N.replace$default(r0.getSerialName(), "?", "", false, 4, null);
        if(A.areEqual(r0.getKind(), y.INSTANCE)) {
            return r0.isNullable() ? InternalType.ENUM_NULLABLE : InternalType.ENUM;
        }
        if(A.areEqual(s, "kotlin.Int")) {
            return r0.isNullable() ? InternalType.INT_NULLABLE : InternalType.INT;
        }
        if(A.areEqual(s, "kotlin.Boolean")) {
            return r0.isNullable() ? InternalType.BOOL_NULLABLE : InternalType.BOOL;
        }
        if(A.areEqual(s, "kotlin.Double")) {
            return r0.isNullable() ? InternalType.DOUBLE_NULLABLE : InternalType.DOUBLE;
        }
        if(A.areEqual(s, "kotlin.Double")) {
            return InternalType.DOUBLE;
        }
        if(A.areEqual(s, "kotlin.Float")) {
            return r0.isNullable() ? InternalType.FLOAT_NULLABLE : InternalType.FLOAT;
        }
        if(A.areEqual(s, "kotlin.Long")) {
            return r0.isNullable() ? InternalType.LONG_NULLABLE : InternalType.LONG;
        }
        if(A.areEqual(s, "kotlin.String")) {
            return r0.isNullable() ? InternalType.STRING_NULLABLE : InternalType.STRING;
        }
        if(A.areEqual(s, "kotlin.IntArray")) {
            return InternalType.INT_ARRAY;
        }
        if(A.areEqual(s, "kotlin.DoubleArray")) {
            return InternalType.DOUBLE_ARRAY;
        }
        if(A.areEqual(s, "kotlin.BooleanArray")) {
            return InternalType.BOOL_ARRAY;
        }
        if(A.areEqual(s, "kotlin.FloatArray")) {
            return InternalType.FLOAT_ARRAY;
        }
        if(A.areEqual(s, "kotlin.LongArray")) {
            return InternalType.LONG_ARRAY;
        }
        if(A.areEqual(s, "kotlin.Array")) {
            return InternalType.ARRAY;
        }
        return N.startsWith$default(s, "kotlin.collections.ArrayList", false, 2, null) ? InternalType.LIST : InternalType.UNKNOWN;
    }

    public static final t0 getNavType(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        InternalType internalType0 = q.b(r0);
        int[] arr_v = p.$EnumSwitchMapping$0;
        switch(arr_v[internalType0.ordinal()]) {
            case 1: {
                return t0.IntType;
            }
            case 2: {
                return t0.BoolType;
            }
            case 3: {
                return t0.FloatType;
            }
            case 4: {
                return t0.LongType;
            }
            case 5: {
                return o.INSTANCE.getStringNonNullableType();
            }
            case 6: {
                return t0.StringType;
            }
            case 7: {
                Class class0 = q.a(r0);
                t0 t00 = t0.Companion.parseSerializableOrParcelableType$navigation_common_release(class0, false);
                return t00 == null ? u.INSTANCE : t00;
            }
            case 8: {
                return o.INSTANCE.getIntNullableType();
            }
            case 9: {
                return o.INSTANCE.getBoolNullableType();
            }
            case 10: {
                return o.INSTANCE.getDoubleType();
            }
            case 11: {
                return o.INSTANCE.getDoubleNullableType();
            }
            case 12: {
                return o.INSTANCE.getFloatNullableType();
            }
            case 13: {
                return o.INSTANCE.getLongNullableType();
            }
            case 14: {
                return t0.IntArrayType;
            }
            case 15: {
                return t0.BoolArrayType;
            }
            case 16: {
                return o.INSTANCE.getDoubleArrayType();
            }
            case 17: {
                return t0.FloatArrayType;
            }
            case 18: {
                return t0.LongArrayType;
            }
            case 19: {
                return q.b(r0.getElementDescriptor(0)) == InternalType.STRING ? t0.StringArrayType : u.INSTANCE;
            }
            case 20: {
                switch(arr_v[q.b(r0.getElementDescriptor(0)).ordinal()]) {
                    case 1: {
                        return t0.IntListType;
                    }
                    case 2: {
                        return t0.BoolListType;
                    }
                    case 3: {
                        return t0.FloatListType;
                    }
                    case 4: {
                        return t0.LongListType;
                    }
                    case 5: {
                        return t0.StringListType;
                    }
                    case 6: {
                        return o.INSTANCE.getStringNullableListType();
                    }
                    case 7: {
                        Class class1 = q.a(r0.getElementDescriptor(0));
                        A.checkNotNull(class1, "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>>");
                        return new f(class1);
                    }
                    default: {
                        return u.INSTANCE;
                    }
                }
            }
            case 21: {
                Class class2 = q.a(r0);
                if(Enum.class.isAssignableFrom(class2)) {
                    A.checkNotNull(class2, "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>?>");
                    return new g(class2);
                }
                return u.INSTANCE;
            }
            default: {
                return u.INSTANCE;
            }
        }
    }

    public static final boolean matchKType(r r0, kotlin.reflect.A a0) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(a0, "kType");
        if(r0.isNullable() != a0.isMarkedNullable()) {
            return false;
        }
        b b0 = j.serializerOrNull(a0);
        if(b0 == null) {
            throw new IllegalStateException("Custom serializers declared directly on a class field via @Serializable(with = ...) is currently not supported by safe args for both custom types and third-party types. Please use @Serializable or @Serializable(with = ...) on the class or object declaration.");
        }
        return A.areEqual(r0, b0.getDescriptor());
    }
}

