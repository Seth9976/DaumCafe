package kotlinx.serialization.modules;

import U7.l;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public abstract class SerializersModuleCollector.DefaultImpls {
    public static void contextual(h h0, d d0, b b0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(b0, "serializer");
        h0.contextual(d0, new SerializersModuleCollector.contextual.1(b0));
    }

    @f
    public static void polymorphicDefault(h h0, d d0, l l0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultDeserializerProvider");
        h0.polymorphicDefaultDeserializer(d0, l0);
    }
}

