package kotlinx.serialization.modules;

import U7.l;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class i implements h {
    public final g a;

    public i(g g0) {
        super();
        this.a = g0;
    }

    @Override  // kotlinx.serialization.modules.h
    public void contextual(d d0, l l0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(l0, "provider");
        b b0 = new b(l0);
        this.a.registerSerializer(d0, b0, true);
    }

    @Override  // kotlinx.serialization.modules.h
    public void contextual(d d0, kotlinx.serialization.b b0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(b0, "serializer");
        a a0 = new a(b0);
        this.a.registerSerializer(d0, a0, true);
    }

    @Override  // kotlinx.serialization.modules.h
    public void polymorphic(d d0, d d1, kotlinx.serialization.b b0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(d1, "actualClass");
        A.checkNotNullParameter(b0, "actualSerializer");
        this.a.registerPolymorphicSerializer(d0, d1, b0, true);
    }

    @Override  // kotlinx.serialization.modules.h
    @f
    public void polymorphicDefault(d d0, l l0) {
        SerializersModuleCollector.DefaultImpls.polymorphicDefault(this, d0, l0);
    }

    @Override  // kotlinx.serialization.modules.h
    public void polymorphicDefaultDeserializer(d d0, l l0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultDeserializerProvider");
        this.a.registerDefaultPolymorphicDeserializer(d0, l0, true);
    }

    @Override  // kotlinx.serialization.modules.h
    public void polymorphicDefaultSerializer(d d0, l l0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultSerializerProvider");
        this.a.registerDefaultPolymorphicSerializer(d0, l0, true);
    }
}

