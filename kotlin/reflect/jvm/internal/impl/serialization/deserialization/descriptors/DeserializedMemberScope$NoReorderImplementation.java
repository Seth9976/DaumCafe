package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import U7.l;
import androidx.compose.animation.j0;
import g8.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.U0;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public final class DeserializedMemberScope.NoReorderImplementation implements h {
    public final List a;
    public final List b;
    public final List c;
    public final y d;
    public final y e;
    public final y f;
    public final y g;
    public final y h;
    public final y i;
    public final y j;
    public final y k;
    public final y l;
    public final y m;
    public final i n;
    public static final z[] o;

    static {
        DeserializedMemberScope.NoReorderImplementation.o = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "allProperties", "getAllProperties()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.NoReorderImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};
    }

    public DeserializedMemberScope.NoReorderImplementation(i i0, List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "functionList");
        A.checkNotNullParameter(list1, "propertyList");
        A.checkNotNullParameter(list2, "typeAliasList");
        this.n = i0;
        super();
        this.a = list0;
        this.b = list1;
        if(!((o)i0.a.getComponents().getConfiguration()).getTypeAliasesAllowed()) {
            list2 = h0.emptyList();
        }
        this.c = list2;
        this.d = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return DeserializedMemberScope.NoReorderImplementation.access$computeFunctions(DeserializedMemberScope.NoReorderImplementation.this);
            }
        });
        this.e = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return DeserializedMemberScope.NoReorderImplementation.access$computeProperties(DeserializedMemberScope.NoReorderImplementation.this);
            }
        });
        this.f = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return DeserializedMemberScope.NoReorderImplementation.access$computeTypeAliases(DeserializedMemberScope.NoReorderImplementation.this);
            }
        });
        this.g = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.plus(DeserializedMemberScope.NoReorderImplementation.access$getDeclaredFunctions(DeserializedMemberScope.NoReorderImplementation.this), DeserializedMemberScope.NoReorderImplementation.access$computeAllNonDeclaredFunctions(DeserializedMemberScope.NoReorderImplementation.this));
            }
        });
        this.h = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.plus(DeserializedMemberScope.NoReorderImplementation.access$getDeclaredProperties(DeserializedMemberScope.NoReorderImplementation.this), DeserializedMemberScope.NoReorderImplementation.access$computeAllNonDeclaredProperties(DeserializedMemberScope.NoReorderImplementation.this));
            }
        });
        this.i = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                Iterable iterable0 = DeserializedMemberScope.NoReorderImplementation.access$getAllTypeAliases(DeserializedMemberScope.NoReorderImplementation.this);
                Map map0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
                for(Object object0: iterable0) {
                    kotlin.reflect.jvm.internal.impl.name.i i0 = ((r)(((u0)object0))).getName();
                    A.checkNotNullExpressionValue(i0, "it.name");
                    map0.put(i0, object0);
                }
                return map0;
            }
        });
        this.j = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                Iterable iterable0 = DeserializedMemberScope.NoReorderImplementation.access$getAllFunctions(DeserializedMemberScope.NoReorderImplementation.this);
                Map map0 = new LinkedHashMap();
                for(Object object0: iterable0) {
                    kotlin.reflect.jvm.internal.impl.name.i i0 = ((r)(((m0)object0))).getName();
                    A.checkNotNullExpressionValue(i0, "it.name");
                    Object object1 = map0.get(i0);
                    if(object1 == null) {
                        object1 = new ArrayList();
                        map0.put(i0, object1);
                    }
                    ((List)object1).add(object0);
                }
                return map0;
            }
        });
        this.k = ((v)i0.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                Iterable iterable0 = DeserializedMemberScope.NoReorderImplementation.access$getAllProperties(DeserializedMemberScope.NoReorderImplementation.this);
                Map map0 = new LinkedHashMap();
                for(Object object0: iterable0) {
                    kotlin.reflect.jvm.internal.impl.name.i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0).getName();
                    A.checkNotNullExpressionValue(i0, "it.name");
                    Object object1 = map0.get(i0);
                    if(object1 == null) {
                        object1 = new ArrayList();
                        map0.put(i0, object1);
                    }
                    ((List)object1).add(object0);
                }
                return map0;
            }
        });
        this.l = ((v)i0.a.getStorageManager()).createLazyValue(new a(i0) {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                i.this = i0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                i i0 = DeserializedMemberScope.NoReorderImplementation.this.n;
                for(Object object0: DeserializedMemberScope.NoReorderImplementation.access$getFunctionList$p(DeserializedMemberScope.NoReorderImplementation.this)) {
                    linkedHashSet0.add(B.getName(i0.a.getNameResolver(), ((ProtoBuf.Function)(((E)object0))).getName()));
                }
                return U0.plus(linkedHashSet0, i.this.g());
            }
        });
        this.m = ((v)i0.a.getStorageManager()).createLazyValue(new a(i0) {
            {
                DeserializedMemberScope.NoReorderImplementation.this = deserializedMemberScope$NoReorderImplementation0;
                i.this = i0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                i i0 = DeserializedMemberScope.NoReorderImplementation.this.n;
                for(Object object0: DeserializedMemberScope.NoReorderImplementation.access$getPropertyList$p(DeserializedMemberScope.NoReorderImplementation.this)) {
                    linkedHashSet0.add(B.getName(i0.a.getNameResolver(), ((ProtoBuf.Property)(((E)object0))).getName()));
                }
                return U0.plus(linkedHashSet0, i.this.h());
            }
        });
    }

    public static final List access$computeAllNonDeclaredFunctions(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        i i0 = deserializedMemberScope$NoReorderImplementation0.n;
        Iterable iterable0 = i0.g();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            kotlin.reflect.jvm.internal.impl.name.i i1 = (kotlin.reflect.jvm.internal.impl.name.i)object0;
            Iterable iterable1 = (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.d, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[0]);
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: iterable1) {
                if(A.areEqual(((m)object1).getName(), i1)) {
                    arrayList0.add(object1);
                }
            }
            i0.c(i1, arrayList0);
            n0.addAll(list0, arrayList0.subList(arrayList0.size(), arrayList0.size()));
        }
        return list0;
    }

    public static final List access$computeAllNonDeclaredProperties(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        i i0 = deserializedMemberScope$NoReorderImplementation0.n;
        Iterable iterable0 = i0.h();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            kotlin.reflect.jvm.internal.impl.name.i i1 = (kotlin.reflect.jvm.internal.impl.name.i)object0;
            Iterable iterable1 = (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.e, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[1]);
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: iterable1) {
                if(A.areEqual(((m)object1).getName(), i1)) {
                    arrayList0.add(object1);
                }
            }
            i0.d(i1, arrayList0);
            n0.addAll(list0, arrayList0.subList(arrayList0.size(), arrayList0.size()));
        }
        return list0;
    }

    public static final List access$computeFunctions(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        List list0 = new ArrayList();
        for(Object object0: deserializedMemberScope$NoReorderImplementation0.a) {
            m0 m00 = deserializedMemberScope$NoReorderImplementation0.n.a.getMemberDeserializer().loadFunction(((ProtoBuf.Function)(((E)object0))));
            if(!deserializedMemberScope$NoReorderImplementation0.n.j(m00)) {
                m00 = null;
            }
            if(m00 != null) {
                ((ArrayList)list0).add(m00);
            }
        }
        return list0;
    }

    public static final List access$computeProperties(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        List list0 = new ArrayList();
        for(Object object0: deserializedMemberScope$NoReorderImplementation0.b) {
            kotlin.reflect.jvm.internal.impl.descriptors.h0 h00 = deserializedMemberScope$NoReorderImplementation0.n.a.getMemberDeserializer().loadProperty(((ProtoBuf.Property)(((E)object0))));
            if(h00 != null) {
                ((ArrayList)list0).add(h00);
            }
        }
        return list0;
    }

    public static final List access$computeTypeAliases(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        List list0 = new ArrayList();
        for(Object object0: deserializedMemberScope$NoReorderImplementation0.c) {
            u0 u00 = deserializedMemberScope$NoReorderImplementation0.n.a.getMemberDeserializer().loadTypeAlias(((ProtoBuf.TypeAlias)(((E)object0))));
            if(u00 != null) {
                ((ArrayList)list0).add(u00);
            }
        }
        return list0;
    }

    public static final List access$getAllFunctions(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        deserializedMemberScope$NoReorderImplementation0.getClass();
        return (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.g, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[3]);
    }

    public static final List access$getAllProperties(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        deserializedMemberScope$NoReorderImplementation0.getClass();
        return (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.h, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[4]);
    }

    public static final List access$getAllTypeAliases(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        deserializedMemberScope$NoReorderImplementation0.getClass();
        return (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.f, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[2]);
    }

    public static final List access$getDeclaredFunctions(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        deserializedMemberScope$NoReorderImplementation0.getClass();
        return (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.d, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[0]);
    }

    public static final List access$getDeclaredProperties(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        deserializedMemberScope$NoReorderImplementation0.getClass();
        return (List)D.getValue(deserializedMemberScope$NoReorderImplementation0.e, deserializedMemberScope$NoReorderImplementation0, DeserializedMemberScope.NoReorderImplementation.o[1]);
    }

    public static final List access$getFunctionList$p(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        return deserializedMemberScope$NoReorderImplementation0.a;
    }

    public static final List access$getPropertyList$p(DeserializedMemberScope.NoReorderImplementation deserializedMemberScope$NoReorderImplementation0) {
        return deserializedMemberScope$NoReorderImplementation0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public void addFunctionsAndPropertiesTo(Collection collection0, kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0, b b0) {
        A.checkNotNullParameter(collection0, "result");
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        A.checkNotNullParameter(b0, "location");
        z[] arr_z = DeserializedMemberScope.NoReorderImplementation.o;
        if(i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getVARIABLES_MASK())) {
            for(Object object0: ((List)D.getValue(this.h, this, arr_z[4]))) {
                kotlin.reflect.jvm.internal.impl.name.i i1 = ((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0).getName();
                A.checkNotNullExpressionValue(i1, "it.name");
                if(((Boolean)l0.invoke(i1)).booleanValue()) {
                    collection0.add(object0);
                }
            }
        }
        if(i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getFUNCTIONS_MASK())) {
            for(Object object1: ((List)D.getValue(this.g, this, arr_z[3]))) {
                kotlin.reflect.jvm.internal.impl.name.i i2 = ((r)(((m0)object1))).getName();
                A.checkNotNullExpressionValue(i2, "it.name");
                if(((Boolean)l0.invoke(i2)).booleanValue()) {
                    collection0.add(object1);
                }
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        if(!this.getFunctionNames().contains(i0)) {
            return h0.emptyList();
        }
        Collection collection0 = (Collection)((Map)D.getValue(this.j, this, DeserializedMemberScope.NoReorderImplementation.o[6])).get(i0);
        return collection0 == null ? h0.emptyList() : collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        if(!this.getVariableNames().contains(i0)) {
            return h0.emptyList();
        }
        Collection collection0 = (Collection)((Map)D.getValue(this.k, this, DeserializedMemberScope.NoReorderImplementation.o[7])).get(i0);
        return collection0 == null ? h0.emptyList() : collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Set getFunctionNames() {
        return (Set)D.getValue(this.l, this, DeserializedMemberScope.NoReorderImplementation.o[8]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public u0 getTypeAliasByName(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        return (u0)((Map)D.getValue(this.i, this, DeserializedMemberScope.NoReorderImplementation.o[5])).get(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Set getTypeAliasNames() {
        Set set0 = new LinkedHashSet();
        for(Object object0: this.c) {
            set0.add(B.getName(this.n.a.getNameResolver(), ((ProtoBuf.TypeAlias)(((E)object0))).getName()));
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Set getVariableNames() {
        return (Set)D.getValue(this.m, this, DeserializedMemberScope.NoReorderImplementation.o[9]);
    }
}

