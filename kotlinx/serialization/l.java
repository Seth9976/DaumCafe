package kotlinx.serialization;

import I8.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.G;
import kotlin.collections.i0;
import kotlin.reflect.A;
import kotlin.reflect.E;
import kotlin.reflect.d;
import kotlinx.serialization.internal.A0;
import kotlinx.serialization.internal.J;
import kotlinx.serialization.internal.L;
import kotlinx.serialization.internal.X;
import kotlinx.serialization.internal.Z;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.f;

public abstract class l {
    public static final b a(f f0, A a0, boolean z) {
        b b1;
        b b0;
        d d0 = s0.kclass(a0);
        boolean z1 = a0.isMarkedNullable();
        Iterable iterable0 = a0.getArguments();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(s0.typeOrThrow(((E)object0)));
        }
        if(arrayList0.isEmpty()) {
            b0 = i.findCachedSerializer(d0, z1);
        }
        else {
            Object object1 = i.findParametrizedCachedSerializer(d0, arrayList0, z1);
            if(Result.isFailure-impl(object1)) {
                object1 = null;
            }
            b0 = (b)object1;
        }
        if(b0 != null) {
            return b0;
        }
        if(arrayList0.isEmpty()) {
            b1 = f.getContextual$default(f0, d0, null, 2, null);
        }
        else {
            List list0 = j.serializersForParameters(f0, arrayList0, z);
            if(list0 == null) {
                return null;
            }
            b b2 = j.parametrizedSerializerOrNull(d0, list0, new SerializersKt__SerializersKt.serializerByKTypeImpl.contextualSerializer.1(arrayList0));
            b1 = b2 == null ? f0.getContextual(d0, list0) : b2;
        }
        if(b1 != null) {
            if(z1) {
                return a.getNullable(b1);
            }
            kotlin.jvm.internal.A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
            return b1;
        }
        return null;
    }

    public static final b noCompiledSerializer(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "forClass");
        throw new SerializationException(s0.notRegisteredMessage(s));
    }

    public static final b noCompiledSerializer(f f0, d d0) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "module");
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "kClass");
        b b0 = f.getContextual$default(f0, d0, null, 2, null);
        if(b0 != null) {
            return b0;
        }
        s0.serializerNotRegistered(d0);
        throw new KotlinNothingValueException();
    }

    public static final b noCompiledSerializer(f f0, d d0, b[] arr_b) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "module");
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "kClass");
        kotlin.jvm.internal.A.checkNotNullParameter(arr_b, "argSerializers");
        b b0 = f0.getContextual(d0, G.asList(arr_b));
        if(b0 != null) {
            return b0;
        }
        s0.serializerNotRegistered(d0);
        throw new KotlinNothingValueException();
    }

    public static final b parametrizedSerializerOrNull(d d0, List list0, U7.a a0) {
        b b0;
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "serializers");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "elementClassifierIfArray");
        if((((kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Collection.class)) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(List.class))) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(List.class))) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(ArrayList.class)))) {
            b0 = new kotlinx.serialization.internal.f(((b)list0.get(0)));
        }
        else if(kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(HashSet.class))) {
            b0 = new L(((b)list0.get(0)));
        }
        else if(((kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Set.class)) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Set.class))) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(LinkedHashSet.class)))) {
            b0 = new Z(((b)list0.get(0)));
        }
        else if(kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(HashMap.class))) {
            b0 = new J(((b)list0.get(0)), ((b)list0.get(1)));
        }
        else if(((kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Map.class)) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Map.class))) ? true : kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(LinkedHashMap.class)))) {
            b0 = new X(((b)list0.get(0)), ((b)list0.get(1)));
        }
        else if(kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Map.Entry.class))) {
            b0 = a.MapEntrySerializer(((b)list0.get(0)), ((b)list0.get(1)));
        }
        else if(kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Pair.class))) {
            b0 = a.PairSerializer(((b)list0.get(0)), ((b)list0.get(1)));
        }
        else if(kotlin.jvm.internal.A.areEqual(d0, kotlin.jvm.internal.G.getOrCreateKotlinClass(Triple.class))) {
            b0 = a.TripleSerializer(((b)list0.get(0)), ((b)list0.get(1)), ((b)list0.get(2)));
        }
        else if(r0.isReferenceArray(d0)) {
            Object object0 = a0.invoke();
            kotlin.jvm.internal.A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            b0 = a.ArraySerializer(((d)object0), ((b)list0.get(0)));
        }
        else {
            b0 = null;
        }
        if(b0 == null) {
            b[] arr_b = (b[])list0.toArray(new b[0]);
            return r0.constructSerializerForGivenTypeArgs(d0, ((b[])Arrays.copyOf(arr_b, arr_b.length)));
        }
        return b0;
    }

    public static final b serializer() {
        kotlin.jvm.internal.A.reifiedOperationMarker(6, "T");
        b b0 = j.serializer(null);
        kotlin.jvm.internal.A.checkNotNull(b0, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return b0;
    }

    public static final b serializer(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        return j.serializer(SerializersModuleBuildersKt.EmptySerializersModule(), a0);
    }

    public static final b serializer(d d0) {
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "<this>");
        b b0 = j.serializerOrNull(d0);
        if(b0 != null) {
            return b0;
        }
        s0.serializerNotRegistered(d0);
        throw new KotlinNothingValueException();
    }

    public static final b serializer(d d0, List list0, boolean z) {
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "kClass");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "typeArgumentsSerializers");
        return j.serializer(SerializersModuleBuildersKt.EmptySerializersModule(), d0, list0, z);
    }

    public static final b serializer(f f0) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        kotlin.jvm.internal.A.reifiedOperationMarker(6, "T");
        b b0 = j.serializer(f0, null);
        kotlin.jvm.internal.A.checkNotNull(b0, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return b0;
    }

    public static final b serializer(f f0, A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        b b0 = l.a(f0, a0, true);
        if(b0 != null) {
            return b0;
        }
        r0.platformSpecificSerializerNotRegistered(s0.kclass(a0));
        throw new KotlinNothingValueException();
    }

    public static final b serializer(f f0, d d0, List list0, boolean z) {
        b b1;
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "kClass");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "typeArgumentsSerializers");
        b b0 = null;
        if(list0.isEmpty()) {
            b1 = j.serializerOrNull(d0);
            if(b1 == null) {
                b1 = f.getContextual$default(f0, d0, null, 2, null);
            }
        }
        else {
            try {
                b b2 = j.parametrizedSerializerOrNull(d0, list0, SerializersKt__SerializersKt.serializerByKClassImpl.serializer.1.INSTANCE);
                b1 = b2 == null ? f0.getContextual(d0, list0) : b2;
            }
            catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
                throw new SerializationException("Unable to retrieve a serializer, the number of passed type serializers differs from the actual number of generic parameters", indexOutOfBoundsException0);
            }
        }
        if(b1 != null) {
            if(z) {
                b0 = a.getNullable(b1);
            }
            else {
                kotlin.jvm.internal.A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
                b0 = b1;
            }
        }
        if(b0 != null) {
            return b0;
        }
        r0.platformSpecificSerializerNotRegistered(d0);
        throw new KotlinNothingValueException();
    }

    public static final b serializerOrNull(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        return j.serializerOrNull(SerializersModuleBuildersKt.EmptySerializersModule(), a0);
    }

    public static final b serializerOrNull(d d0) {
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "<this>");
        b b0 = r0.compiledSerializerImpl(d0);
        return b0 == null ? A0.builtinSerializerOrNull(d0) : b0;
    }

    public static final b serializerOrNull(f f0, A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        return l.a(f0, a0, false);
    }

    public static final List serializersForParameters(f f0, List list0, boolean z) {
        List list1;
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "typeArguments");
        if(z) {
            list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(j.serializer(f0, ((A)object0)));
            }
            return list1;
        }
        list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object1: list0) {
            b b0 = j.serializerOrNull(f0, ((A)object1));
            if(b0 == null) {
                return null;
            }
            list1.add(b0);
        }
        return list1;
    }
}

