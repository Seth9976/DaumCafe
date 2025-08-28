package kotlinx.serialization.modules;

import U7.l;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.I0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class g implements h {
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;

    public g() {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
    }

    public final f build() {
        return new e(this.a, this.b, this.c, this.d, this.e);
    }

    @Override  // kotlinx.serialization.modules.h
    public void contextual(d d0, l l0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(l0, "provider");
        g.registerSerializer$default(this, d0, new b(l0), false, 4, null);
    }

    @Override  // kotlinx.serialization.modules.h
    public void contextual(d d0, kotlinx.serialization.b b0) {
        A.checkNotNullParameter(d0, "kClass");
        A.checkNotNullParameter(b0, "serializer");
        g.registerSerializer$default(this, d0, new a(b0), false, 4, null);
    }

    public final void include(f f0) {
        A.checkNotNullParameter(f0, "module");
        f0.dumpTo(this);
    }

    @Override  // kotlinx.serialization.modules.h
    public void polymorphic(d d0, d d1, kotlinx.serialization.b b0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(d1, "actualClass");
        A.checkNotNullParameter(b0, "actualSerializer");
        g.registerPolymorphicSerializer$default(this, d0, d1, b0, false, 8, null);
    }

    @Override  // kotlinx.serialization.modules.h
    @kotlin.f
    public void polymorphicDefault(d d0, l l0) {
        SerializersModuleCollector.DefaultImpls.polymorphicDefault(this, d0, l0);
    }

    @Override  // kotlinx.serialization.modules.h
    public void polymorphicDefaultDeserializer(d d0, l l0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultDeserializerProvider");
        this.registerDefaultPolymorphicDeserializer(d0, l0, false);
    }

    @Override  // kotlinx.serialization.modules.h
    public void polymorphicDefaultSerializer(d d0, l l0) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultSerializerProvider");
        this.registerDefaultPolymorphicSerializer(d0, l0, false);
    }

    public final void registerDefaultPolymorphicDeserializer(d d0, l l0, boolean z) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultDeserializerProvider");
        HashMap hashMap0 = this.e;
        l l1 = (l)hashMap0.get(d0);
        if(l1 != null && !A.areEqual(l1, l0) && !z) {
            throw new IllegalArgumentException("Default deserializers provider for " + d0 + " is already registered: " + l1);
        }
        hashMap0.put(d0, l0);
    }

    public final void registerDefaultPolymorphicSerializer(d d0, l l0, boolean z) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(l0, "defaultSerializerProvider");
        HashMap hashMap0 = this.c;
        l l1 = (l)hashMap0.get(d0);
        if(l1 != null && !A.areEqual(l1, l0) && !z) {
            throw new IllegalArgumentException("Default serializers provider for " + d0 + " is already registered: " + l1);
        }
        hashMap0.put(d0, l0);
    }

    public final void registerPolymorphicSerializer(d d0, d d1, kotlinx.serialization.b b0, boolean z) {
        A.checkNotNullParameter(d0, "baseClass");
        A.checkNotNullParameter(d1, "concreteClass");
        A.checkNotNullParameter(b0, "concreteSerializer");
        String s = b0.getDescriptor().getSerialName();
        HashMap hashMap0 = this.b;
        Object object0 = hashMap0.get(d0);
        if(object0 == null) {
            object0 = new HashMap();
            hashMap0.put(d0, object0);
        }
        kotlinx.serialization.b b1 = (kotlinx.serialization.b)((Map)object0).get(d1);
        HashMap hashMap1 = this.d;
        Object object1 = hashMap1.get(d0);
        if(object1 == null) {
            object1 = new HashMap();
            hashMap1.put(d0, object1);
        }
        if(z) {
            if(b1 != null) {
                ((Map)object1).remove(b1.getDescriptor().getSerialName());
            }
            ((Map)object0).put(d1, b0);
            ((Map)object1).put(s, b0);
            return;
        }
        if(b1 != null) {
            if(!A.areEqual(b1, b0)) {
                throw new SerializerAlreadyRegisteredException(d0, d1);
            }
            ((Map)object1).remove(b1.getDescriptor().getSerialName());
        }
        kotlinx.serialization.b b2 = (kotlinx.serialization.b)((Map)object1).get(s);
        if(b2 != null) {
            Object object2 = null;
            Object object3 = hashMap0.get(d0);
            A.checkNotNull(object3);
            for(Object object4: I0.asSequence(((Map)object3))) {
                if(((Map.Entry)object4).getValue() == b2) {
                    object2 = object4;
                    break;
                }
            }
            throw new IllegalArgumentException("Multiple polymorphic serializers for base class \'" + d0 + "\' have the same serial name \'" + s + "\': \'" + d1 + "\' and \'" + ((Map.Entry)object2) + '\'');
        }
        ((Map)object0).put(d1, b0);
        ((Map)object1).put(s, b0);
    }

    public static void registerPolymorphicSerializer$default(g g0, d d0, d d1, kotlinx.serialization.b b0, boolean z, int v, Object object0) {
        if((v & 8) != 0) {
            z = false;
        }
        g0.registerPolymorphicSerializer(d0, d1, b0, z);
    }

    public final void registerSerializer(d d0, c c0, boolean z) {
        A.checkNotNullParameter(d0, "forClass");
        A.checkNotNullParameter(c0, "provider");
        HashMap hashMap0 = this.a;
        if(!z) {
            c c1 = (c)hashMap0.get(d0);
            if(c1 != null && !A.areEqual(c1, c0)) {
                throw new SerializerAlreadyRegisteredException("Contextual serializer or serializer provider for " + d0 + " already registered in this module");
            }
        }
        hashMap0.put(d0, c0);
    }

    public static void registerSerializer$default(g g0, d d0, c c0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        g0.registerSerializer(d0, c0, z);
    }
}

