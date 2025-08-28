package kotlinx.serialization;

import T7.a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import kotlinx.serialization.internal.A0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.f;

public abstract class k {
    public static final Class a(Type type0) {
        if(type0 instanceof Class) {
            return (Class)type0;
        }
        if(type0 instanceof ParameterizedType) {
            Type type1 = ((ParameterizedType)type0).getRawType();
            A.checkNotNullExpressionValue(type1, "getRawType(...)");
            return k.a(type1);
        }
        if(type0 instanceof WildcardType) {
            Type[] arr_type = ((WildcardType)type0).getUpperBounds();
            A.checkNotNullExpressionValue(arr_type, "getUpperBounds(...)");
            Object object0 = b0.first(arr_type);
            A.checkNotNullExpressionValue(object0, "first(...)");
            return k.a(((Type)object0));
        }
        if(!(type0 instanceof GenericArrayType)) {
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type0 + " has type " + G.getOrCreateKotlinClass(type0.getClass()));
        }
        Type type2 = ((GenericArrayType)type0).getGenericComponentType();
        A.checkNotNullExpressionValue(type2, "getGenericComponentType(...)");
        return k.a(type2);
    }

    public static final b b(f f0, Class class0, List list0) {
        b[] arr_b = (b[])list0.toArray(new b[0]);
        b b0 = r0.constructSerializerForGivenTypeArgs(class0, ((b[])Arrays.copyOf(arr_b, arr_b.length)));
        if(b0 != null) {
            return b0;
        }
        d d0 = a.getKotlinClass(class0);
        b b1 = A0.builtinSerializerOrNull(d0);
        return b1 == null ? f0.getContextual(d0, list0) : b1;
    }

    public static final b c(f f0, Type type0, boolean z) {
        ArrayList arrayList0;
        b b2;
        b b1;
        d d0;
        b b0;
        if(type0 instanceof GenericArrayType) {
            Type type1 = ((GenericArrayType)type0).getGenericComponentType();
            if(type1 instanceof WildcardType) {
                Type[] arr_type = ((WildcardType)type1).getUpperBounds();
                A.checkNotNullExpressionValue(arr_type, "getUpperBounds(...)");
                type1 = (Type)b0.first(arr_type);
            }
            A.checkNotNull(type1);
            if(z) {
                b0 = j.serializer(f0, type1);
            }
            else {
                b0 = j.serializerOrNull(f0, type1);
                if(b0 != null) {
                    goto label_12;
                }
                return null;
            }
        label_12:
            if(type1 instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType)type1).getRawType();
                A.checkNotNull(type2, "null cannot be cast to non-null type java.lang.Class<*>");
                d0 = a.getKotlinClass(((Class)type2));
            }
            else if(type1 instanceof d) {
                d0 = (d)type1;
            }
            else {
                throw new IllegalStateException("unsupported type in GenericArray: " + G.getOrCreateKotlinClass(type1.getClass()));
            }
            A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            b1 = I8.a.ArraySerializer(d0, b0);
            A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return b1;
        }
        if(type0 instanceof Class) {
            if(((Class)type0).isArray() && !((Class)type0).getComponentType().isPrimitive()) {
                Class class0 = ((Class)type0).getComponentType();
                A.checkNotNullExpressionValue(class0, "getComponentType(...)");
                if(z) {
                    b2 = j.serializer(f0, class0);
                    goto label_33;
                }
                b2 = j.serializerOrNull(f0, class0);
                if(b2 != null) {
                label_33:
                    d d1 = a.getKotlinClass(class0);
                    A.checkNotNull(d1, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                    b b3 = I8.a.ArraySerializer(d1, b2);
                    A.checkNotNull(b3, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return b3;
                }
                return null;
            }
            A.checkNotNull(((Class)type0), "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            return k.b(f0, ((Class)type0), h0.emptyList());
        }
        if(type0 instanceof ParameterizedType) {
            Type type3 = ((ParameterizedType)type0).getRawType();
            A.checkNotNull(type3, "null cannot be cast to non-null type java.lang.Class<*>");
            Type[] arr_type1 = ((ParameterizedType)type0).getActualTypeArguments();
            A.checkNotNull(arr_type1);
            if(z) {
                arrayList0 = new ArrayList(arr_type1.length);
                for(int v = 0; v < arr_type1.length; ++v) {
                    Type type4 = arr_type1[v];
                    A.checkNotNull(type4);
                    arrayList0.add(j.serializer(f0, type4));
                }
            }
            else {
                arrayList0 = new ArrayList(arr_type1.length);
                for(int v1 = 0; v1 < arr_type1.length; ++v1) {
                    Type type5 = arr_type1[v1];
                    A.checkNotNull(type5);
                    b b4 = j.serializerOrNull(f0, type5);
                    if(b4 == null) {
                        return null;
                    }
                    arrayList0.add(b4);
                }
            }
            if(Set.class.isAssignableFrom(((Class)type3))) {
                b1 = I8.a.SetSerializer(((b)arrayList0.get(0)));
                A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                return b1;
            }
            if(!List.class.isAssignableFrom(((Class)type3)) && !Collection.class.isAssignableFrom(((Class)type3))) {
                if(Map.class.isAssignableFrom(((Class)type3))) {
                    b1 = I8.a.MapSerializer(((b)arrayList0.get(0)), ((b)arrayList0.get(1)));
                    A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return b1;
                }
                if(Map.Entry.class.isAssignableFrom(((Class)type3))) {
                    b1 = I8.a.MapEntrySerializer(((b)arrayList0.get(0)), ((b)arrayList0.get(1)));
                    A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return b1;
                }
                if(Pair.class.isAssignableFrom(((Class)type3))) {
                    b1 = I8.a.PairSerializer(((b)arrayList0.get(0)), ((b)arrayList0.get(1)));
                    A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return b1;
                }
                if(Triple.class.isAssignableFrom(((Class)type3))) {
                    b1 = I8.a.TripleSerializer(((b)arrayList0.get(0)), ((b)arrayList0.get(1)), ((b)arrayList0.get(2)));
                    A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                    return b1;
                }
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                for(Object object0: arrayList0) {
                    A.checkNotNull(((b)object0), "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
                    arrayList1.add(((b)object0));
                }
                return k.b(f0, ((Class)type3), arrayList1);
            }
            b1 = I8.a.ListSerializer(((b)arrayList0.get(0)));
            A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return b1;
        }
        if(!(type0 instanceof WildcardType)) {
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type0 + " has type " + G.getOrCreateKotlinClass(type0.getClass()));
        }
        Type[] arr_type2 = ((WildcardType)type0).getUpperBounds();
        A.checkNotNullExpressionValue(arr_type2, "getUpperBounds(...)");
        Object object1 = b0.first(arr_type2);
        A.checkNotNullExpressionValue(object1, "first(...)");
        return k.c(f0, ((Type)object1), true);
    }

    public static final b serializer(Type type0) {
        A.checkNotNullParameter(type0, "type");
        return j.serializer(SerializersModuleBuildersKt.EmptySerializersModule(), type0);
    }

    public static final b serializer(f f0, Type type0) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(type0, "type");
        b b0 = k.c(f0, type0, true);
        if(b0 != null) {
            return b0;
        }
        r0.serializerNotRegistered(k.a(type0));
        throw new KotlinNothingValueException();
    }

    public static final b serializerOrNull(Type type0) {
        A.checkNotNullParameter(type0, "type");
        return j.serializerOrNull(SerializersModuleBuildersKt.EmptySerializersModule(), type0);
    }

    public static final b serializerOrNull(f f0, Type type0) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(type0, "type");
        return k.c(f0, type0, false);
    }
}

