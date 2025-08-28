package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import U7.l;
import g8.b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.U0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class DeserializedMemberScope.OptimizedImplementation implements h {
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final Map c;
    public final w d;
    public final w e;
    public final x f;
    public final y g;
    public final y h;
    public final i i;
    public static final z[] j;

    static {
        DeserializedMemberScope.OptimizedImplementation.j = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.OptimizedImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(DeserializedMemberScope.OptimizedImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};
    }

    public DeserializedMemberScope.OptimizedImplementation(i i0, List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "functionList");
        Map map0;
        A.checkNotNullParameter(list1, "propertyList");
        A.checkNotNullParameter(list2, "typeAliasList");
        this.i = i0;
        super();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: list0) {
            kotlin.reflect.jvm.internal.impl.name.i i1 = B.getName(i0.a.getNameResolver(), ((ProtoBuf.Function)(((E)object0))).getName());
            Object object1 = linkedHashMap0.get(i1);
            if(object1 == null) {
                object1 = new ArrayList();
                linkedHashMap0.put(i1, object1);
            }
            ((List)object1).add(object0);
        }
        this.a = DeserializedMemberScope.OptimizedImplementation.a(linkedHashMap0);
        i i2 = this.i;
        LinkedHashMap linkedHashMap1 = new LinkedHashMap();
        for(Object object2: list1) {
            kotlin.reflect.jvm.internal.impl.name.i i3 = B.getName(i2.a.getNameResolver(), ((ProtoBuf.Property)(((E)object2))).getName());
            Object object3 = linkedHashMap1.get(i3);
            if(object3 == null) {
                object3 = new ArrayList();
                linkedHashMap1.put(i3, object3);
            }
            ((List)object3).add(object2);
        }
        this.b = DeserializedMemberScope.OptimizedImplementation.a(linkedHashMap1);
        if(((o)this.i.a.getComponents().getConfiguration()).getTypeAliasesAllowed()) {
            i i4 = this.i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for(Object object4: list2) {
                kotlin.reflect.jvm.internal.impl.name.i i5 = B.getName(i4.a.getNameResolver(), ((ProtoBuf.TypeAlias)(((E)object4))).getName());
                Object object5 = linkedHashMap2.get(i5);
                if(object5 == null) {
                    object5 = new ArrayList();
                    linkedHashMap2.put(i5, object5);
                }
                ((List)object5).add(object4);
            }
            map0 = DeserializedMemberScope.OptimizedImplementation.a(linkedHashMap2);
        }
        else {
            map0 = G0.emptyMap();
        }
        this.c = map0;
        this.d = ((v)this.i.a.getStorageManager()).createMemoizedFunction(new l() {
            {
                DeserializedMemberScope.OptimizedImplementation.this = deserializedMemberScope$OptimizedImplementation0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final Collection invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "it");
                return DeserializedMemberScope.OptimizedImplementation.access$computeFunctions(DeserializedMemberScope.OptimizedImplementation.this, i0);
            }
        });
        this.e = ((v)this.i.a.getStorageManager()).createMemoizedFunction(new l() {
            {
                DeserializedMemberScope.OptimizedImplementation.this = deserializedMemberScope$OptimizedImplementation0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final Collection invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "it");
                return DeserializedMemberScope.OptimizedImplementation.access$computeProperties(DeserializedMemberScope.OptimizedImplementation.this, i0);
            }
        });
        this.f = ((v)this.i.a.getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                DeserializedMemberScope.OptimizedImplementation.this = deserializedMemberScope$OptimizedImplementation0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final u0 invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "it");
                return DeserializedMemberScope.OptimizedImplementation.access$createTypeAlias(DeserializedMemberScope.OptimizedImplementation.this, i0);
            }
        });
        this.g = ((v)this.i.a.getStorageManager()).createLazyValue(new a(this.i) {
            {
                DeserializedMemberScope.OptimizedImplementation.this = deserializedMemberScope$OptimizedImplementation0;
                i.this = i0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return U0.plus(DeserializedMemberScope.OptimizedImplementation.access$getFunctionProtosBytes$p(DeserializedMemberScope.OptimizedImplementation.this).keySet(), i.this.g());
            }
        });
        this.h = ((v)this.i.a.getStorageManager()).createLazyValue(new a(this.i) {
            {
                DeserializedMemberScope.OptimizedImplementation.this = deserializedMemberScope$OptimizedImplementation0;
                i.this = i0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return U0.plus(DeserializedMemberScope.OptimizedImplementation.access$getPropertyProtosBytes$p(DeserializedMemberScope.OptimizedImplementation.this).keySet(), i.this.h());
            }
        });
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap0) {
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object0: linkedHashMap0.entrySet()) {
            Object object1 = ((Map.Entry)object0).getKey();
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            Iterable iterable0 = (Iterable)((Map.Entry)object0).getValue();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object2: iterable0) {
                ((c)object2).writeDelimitedTo(byteArrayOutputStream0);
                arrayList0.add(L.INSTANCE);
            }
            linkedHashMap1.put(object1, byteArrayOutputStream0.toByteArray());
        }
        return linkedHashMap1;
    }

    public static final Collection access$computeFunctions(DeserializedMemberScope.OptimizedImplementation deserializedMemberScope$OptimizedImplementation0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        Collection collection0;
        kotlin.reflect.jvm.internal.impl.protobuf.G g0 = ProtoBuf.Function.PARSER;
        A.checkNotNullExpressionValue(g0, "PARSER");
        byte[] arr_b = (byte[])deserializedMemberScope$OptimizedImplementation0.a.get(i0);
        i i1 = deserializedMemberScope$OptimizedImplementation0.i;
        if(arr_b == null) {
            collection0 = h0.emptyList();
        }
        else {
            List list0 = SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.generateSequence(new DeserializedMemberScope.OptimizedImplementation.computeDescriptors.1.1(g0, new ByteArrayInputStream(arr_b), i1)));
            collection0 = list0 == null ? h0.emptyList() : list0;
        }
        ArrayList arrayList0 = new ArrayList(collection0.size());
        for(Object object0: collection0) {
            A.checkNotNullExpressionValue(((ProtoBuf.Function)object0), "it");
            m0 m00 = i1.a.getMemberDeserializer().loadFunction(((ProtoBuf.Function)object0));
            if(!i1.j(m00)) {
                m00 = null;
            }
            if(m00 != null) {
                arrayList0.add(m00);
            }
        }
        i1.c(i0, arrayList0);
        return kotlin.reflect.jvm.internal.impl.utils.a.compact(arrayList0);
    }

    public static final Collection access$computeProperties(DeserializedMemberScope.OptimizedImplementation deserializedMemberScope$OptimizedImplementation0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        Collection collection0;
        kotlin.reflect.jvm.internal.impl.protobuf.G g0 = ProtoBuf.Property.PARSER;
        A.checkNotNullExpressionValue(g0, "PARSER");
        byte[] arr_b = (byte[])deserializedMemberScope$OptimizedImplementation0.b.get(i0);
        i i1 = deserializedMemberScope$OptimizedImplementation0.i;
        if(arr_b == null) {
            collection0 = h0.emptyList();
        }
        else {
            List list0 = SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.generateSequence(new DeserializedMemberScope.OptimizedImplementation.computeDescriptors.1.1(g0, new ByteArrayInputStream(arr_b), i1)));
            collection0 = list0 == null ? h0.emptyList() : list0;
        }
        ArrayList arrayList0 = new ArrayList(collection0.size());
        for(Object object0: collection0) {
            A.checkNotNullExpressionValue(((ProtoBuf.Property)object0), "it");
            kotlin.reflect.jvm.internal.impl.descriptors.h0 h00 = i1.a.getMemberDeserializer().loadProperty(((ProtoBuf.Property)object0));
            if(h00 != null) {
                arrayList0.add(h00);
            }
        }
        i1.d(i0, arrayList0);
        return kotlin.reflect.jvm.internal.impl.utils.a.compact(arrayList0);
    }

    public static final u0 access$createTypeAlias(DeserializedMemberScope.OptimizedImplementation deserializedMemberScope$OptimizedImplementation0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        byte[] arr_b = (byte[])deserializedMemberScope$OptimizedImplementation0.c.get(i0);
        if(arr_b != null) {
            ProtoBuf.TypeAlias protoBuf$TypeAlias0 = ProtoBuf.TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(arr_b), deserializedMemberScope$OptimizedImplementation0.i.a.getComponents().getExtensionRegistryLite());
            return protoBuf$TypeAlias0 == null ? null : deserializedMemberScope$OptimizedImplementation0.i.a.getMemberDeserializer().loadTypeAlias(protoBuf$TypeAlias0);
        }
        return null;
    }

    public static final Map access$getFunctionProtosBytes$p(DeserializedMemberScope.OptimizedImplementation deserializedMemberScope$OptimizedImplementation0) {
        return deserializedMemberScope$OptimizedImplementation0.a;
    }

    public static final Map access$getPropertyProtosBytes$p(DeserializedMemberScope.OptimizedImplementation deserializedMemberScope$OptimizedImplementation0) {
        return deserializedMemberScope$OptimizedImplementation0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public void addFunctionsAndPropertiesTo(Collection collection0, kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0, b b0) {
        A.checkNotNullParameter(collection0, "result");
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        A.checkNotNullParameter(b0, "location");
        if(i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getVARIABLES_MASK())) {
            Collection collection1 = this.getVariableNames();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: collection1) {
                kotlin.reflect.jvm.internal.impl.name.i i1 = (kotlin.reflect.jvm.internal.impl.name.i)object0;
                if(((Boolean)l0.invoke(i1)).booleanValue()) {
                    arrayList0.addAll(this.getContributedVariables(i1, b0));
                }
            }
            A.checkNotNullExpressionValue(kotlin.reflect.jvm.internal.impl.resolve.i.INSTANCE, "INSTANCE");
            kotlin.collections.m0.sortWith(arrayList0, kotlin.reflect.jvm.internal.impl.resolve.i.INSTANCE);
            collection0.addAll(arrayList0);
        }
        if(i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getFUNCTIONS_MASK())) {
            Collection collection2 = this.getFunctionNames();
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: collection2) {
                kotlin.reflect.jvm.internal.impl.name.i i2 = (kotlin.reflect.jvm.internal.impl.name.i)object1;
                if(((Boolean)l0.invoke(i2)).booleanValue()) {
                    arrayList1.addAll(this.getContributedFunctions(i2, b0));
                }
            }
            A.checkNotNullExpressionValue(kotlin.reflect.jvm.internal.impl.resolve.i.INSTANCE, "INSTANCE");
            kotlin.collections.m0.sortWith(arrayList1, kotlin.reflect.jvm.internal.impl.resolve.i.INSTANCE);
            collection0.addAll(arrayList1);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return !this.getFunctionNames().contains(i0) ? h0.emptyList() : ((Collection)((t)this.d).invoke(i0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return !this.getVariableNames().contains(i0) ? h0.emptyList() : ((Collection)((t)this.e).invoke(i0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Set getFunctionNames() {
        return (Set)D.getValue(this.g, this, DeserializedMemberScope.OptimizedImplementation.j[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public u0 getTypeAliasByName(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        return (u0)this.f.invoke(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Set getTypeAliasNames() {
        return this.c.keySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.h
    public Set getVariableNames() {
        return (Set)D.getValue(this.h, this, DeserializedMemberScope.OptimizedImplementation.j[1]);
    }
}

