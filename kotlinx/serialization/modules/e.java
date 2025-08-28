package kotlinx.serialization.modules;

import U7.l;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.M;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public final class e extends f {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map polyBase2Serializers;

    public e(Map map0, Map map1, Map map2, Map map3, Map map4) {
        A.checkNotNullParameter(map0, "class2ContextualFactory");
        A.checkNotNullParameter(map1, "polyBase2Serializers");
        A.checkNotNullParameter(map2, "polyBase2DefaultSerializerProvider");
        A.checkNotNullParameter(map3, "polyBase2NamedSerializers");
        A.checkNotNullParameter(map4, "polyBase2DefaultDeserializerProvider");
        super(null);
        this.a = map0;
        this.polyBase2Serializers = map1;
        this.b = map2;
        this.c = map3;
        this.d = map4;
    }

    @Override  // kotlinx.serialization.modules.f
    public void dumpTo(h h0) {
        A.checkNotNullParameter(h0, "collector");
        for(Object object0: this.a.entrySet()) {
            d d0 = (d)((Map.Entry)object0).getKey();
            c c0 = (c)((Map.Entry)object0).getValue();
            if(c0 instanceof a) {
                A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                b b0 = ((a)c0).getSerializer();
                A.checkNotNull(b0, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                h0.contextual(d0, b0);
            }
            else if(c0 instanceof kotlinx.serialization.modules.b) {
                h0.contextual(d0, ((kotlinx.serialization.modules.b)c0).getProvider());
            }
        }
        for(Object object1: this.polyBase2Serializers.entrySet()) {
            d d1 = (d)((Map.Entry)object1).getKey();
            for(Object object2: ((Map)((Map.Entry)object1).getValue()).entrySet()) {
                d d2 = (d)((Map.Entry)object2).getKey();
                b b1 = (b)((Map.Entry)object2).getValue();
                A.checkNotNull(d1, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                A.checkNotNull(d2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                A.checkNotNull(b1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                h0.polymorphic(d1, d2, b1);
            }
        }
        for(Object object3: this.b.entrySet()) {
            d d3 = (d)((Map.Entry)object3).getKey();
            l l0 = (l)((Map.Entry)object3).getValue();
            A.checkNotNull(d3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            A.checkNotNull(l0, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \'value\')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            h0.polymorphicDefaultSerializer(d3, ((l)M.beforeCheckcastToFunctionOfArity(l0, 1)));
        }
        for(Object object4: this.d.entrySet()) {
            d d4 = (d)((Map.Entry)object4).getKey();
            l l1 = (l)((Map.Entry)object4).getValue();
            A.checkNotNull(d4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            A.checkNotNull(l1, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \'className\')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            h0.polymorphicDefaultDeserializer(d4, ((l)M.beforeCheckcastToFunctionOfArity(l1, 1)));
        }
    }

    @Override  // kotlinx.serialization.modules.f
    public b getContextual(d d0, List list0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(list0, "typeArgumentsSerializers");
        c c0 = (c)this.a.get(d0);
        b b0 = c0 == null ? null : c0.invoke(list0);
        return b0 instanceof b ? b0 : null;
    }

    @Override  // kotlinx.serialization.modules.f
    public kotlinx.serialization.a getPolymorphic(d d0, String s) {
        A.checkNotNullParameter(d0, "baseClass");
        Map map0 = (Map)this.c.get(d0);
        b b0 = map0 == null ? null : ((b)map0.get(s));
        if(!(b0 instanceof b)) {
            b0 = null;
        }
        if(b0 != null) {
            return b0;
        }
        Object object0 = this.d.get(d0);
        l l0 = M.isFunctionOfArity(object0, 1) ? ((l)object0) : null;
        return l0 == null ? null : ((kotlinx.serialization.a)l0.invoke(s));
    }

    @Override  // kotlinx.serialization.modules.f
    public kotlinx.serialization.h getPolymorphic(d d0, Object object0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(object0, "value");
        if(!d0.isInstance(object0)) {
            return null;
        }
        Map map0 = (Map)this.polyBase2Serializers.get(d0);
        b b0 = map0 == null ? null : ((b)map0.get(G.getOrCreateKotlinClass(object0.getClass())));
        kotlinx.serialization.h h0 = b0 instanceof kotlinx.serialization.h ? b0 : null;
        if(h0 != null) {
            return h0;
        }
        Object object1 = this.b.get(d0);
        l l0 = M.isFunctionOfArity(object1, 1) ? ((l)object1) : null;
        return l0 == null ? null : ((kotlinx.serialization.h)l0.invoke(object0));
    }
}

