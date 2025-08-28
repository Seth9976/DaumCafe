package kotlinx.serialization.modules;

import U7.l;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import kotlinx.serialization.b;

public final class d {
    public final kotlin.reflect.d a;
    public final b b;
    public final ArrayList c;
    public l d;

    public d(kotlin.reflect.d d0, b b0) {
        A.checkNotNullParameter(d0, "baseClass");
        super();
        this.a = d0;
        this.b = b0;
        this.c = new ArrayList();
    }

    public d(kotlin.reflect.d d0, b b0, int v, s s0) {
        if((v & 2) != 0) {
            b0 = null;
        }
        this(d0, b0);
    }

    public final void buildTo(g g0) {
        A.checkNotNullParameter(g0, "builder");
        b b0 = this.b;
        if(b0 != null) {
            g.registerPolymorphicSerializer$default(g0, this.a, this.a, b0, false, 8, null);
        }
        for(Object object0: this.c) {
            Object object1 = ((Pair)object0).component1();
            Object object2 = ((Pair)object0).component2();
            A.checkNotNull(((kotlin.reflect.d)object1), "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder.buildTo$lambda$1>");
            A.checkNotNull(((b)object2), "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            g.registerPolymorphicSerializer$default(g0, this.a, ((kotlin.reflect.d)object1), ((b)object2), false, 8, null);
        }
        l l0 = this.d;
        if(l0 != null) {
            g0.registerDefaultPolymorphicDeserializer(this.a, l0, false);
        }
    }

    @f
    public final void default(l l0) {
        A.checkNotNullParameter(l0, "defaultSerializerProvider");
        this.defaultDeserializer(l0);
    }

    public final void defaultDeserializer(l l0) {
        A.checkNotNullParameter(l0, "defaultDeserializerProvider");
        if(this.d != null) {
            throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.a + ": " + this.d).toString());
        }
        this.d = l0;
    }

    public final void subclass(kotlin.reflect.d d0, b b0) {
        A.checkNotNullParameter(d0, "subclass");
        A.checkNotNullParameter(b0, "serializer");
        Pair pair0 = t.to(d0, b0);
        this.c.add(pair0);
    }
}

