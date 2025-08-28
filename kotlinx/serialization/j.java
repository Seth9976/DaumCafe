package kotlinx.serialization;

import U7.a;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.modules.f;

public abstract class j {
    public static final b noCompiledSerializer(String s) {
        return l.noCompiledSerializer(s);
    }

    public static final b noCompiledSerializer(f f0, d d0) {
        return l.noCompiledSerializer(f0, d0);
    }

    public static final b noCompiledSerializer(f f0, d d0, b[] arr_b) {
        return l.noCompiledSerializer(f0, d0, arr_b);
    }

    public static final b parametrizedSerializerOrNull(d d0, List list0, a a0) {
        return l.parametrizedSerializerOrNull(d0, list0, a0);
    }

    public static final b serializer() {
        A.reifiedOperationMarker(6, "T");
        return j.serializer(null);
    }

    public static final b serializer(Type type0) {
        return k.serializer(type0);
    }

    public static final b serializer(kotlin.reflect.A a0) {
        return l.serializer(a0);
    }

    public static final b serializer(d d0) {
        return l.serializer(d0);
    }

    public static final b serializer(d d0, List list0, boolean z) {
        return l.serializer(d0, list0, z);
    }

    public static final b serializer(f f0) {
        A.reifiedOperationMarker(6, "T");
        return j.serializer(f0, null);
    }

    public static final b serializer(f f0, Type type0) {
        return k.serializer(f0, type0);
    }

    public static final b serializer(f f0, kotlin.reflect.A a0) {
        return l.serializer(f0, a0);
    }

    public static final b serializer(f f0, d d0, List list0, boolean z) {
        return l.serializer(f0, d0, list0, z);
    }

    public static final b serializerOrNull(Type type0) {
        return k.serializerOrNull(type0);
    }

    public static final b serializerOrNull(kotlin.reflect.A a0) {
        return l.serializerOrNull(a0);
    }

    public static final b serializerOrNull(d d0) {
        return l.serializerOrNull(d0);
    }

    public static final b serializerOrNull(f f0, Type type0) {
        return k.serializerOrNull(f0, type0);
    }

    public static final b serializerOrNull(f f0, kotlin.reflect.A a0) {
        return l.serializerOrNull(f0, a0);
    }

    public static final List serializersForParameters(f f0, List list0, boolean z) {
        return l.serializersForParameters(f0, list0, z);
    }
}

