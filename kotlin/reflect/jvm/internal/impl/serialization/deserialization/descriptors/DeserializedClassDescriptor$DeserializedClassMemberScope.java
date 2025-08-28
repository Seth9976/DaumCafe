package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import U7.l;
import g8.b;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.q;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import m8.g;

public final class DeserializedClassDescriptor.DeserializedClassMemberScope extends i {
    public final k f;
    public final y g;
    public final y h;
    public final DeserializedClassDescriptor i;

    public DeserializedClassDescriptor.DeserializedClassMemberScope(DeserializedClassDescriptor deserializedClassDescriptor0, k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        this.i = deserializedClassDescriptor0;
        q q0 = deserializedClassDescriptor0.getC();
        List list0 = deserializedClassDescriptor0.getClassProto().getFunctionList();
        A.checkNotNullExpressionValue(list0, "classProto.functionList");
        List list1 = deserializedClassDescriptor0.getClassProto().getPropertyList();
        A.checkNotNullExpressionValue(list1, "classProto.propertyList");
        List list2 = deserializedClassDescriptor0.getClassProto().getTypeAliasList();
        A.checkNotNullExpressionValue(list2, "classProto.typeAliasList");
        List list3 = deserializedClassDescriptor0.getClassProto().getNestedClassNameList();
        A.checkNotNullExpressionValue(list3, "classProto.nestedClassNameList");
        g g0 = deserializedClassDescriptor0.getC().getNameResolver();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list3, 10));
        for(Object object0: list3) {
            arrayList0.add(B.getName(g0, ((Number)object0).intValue()));
        }
        super(q0, list0, list1, list2, new a() {
            final List $it;

            {
                this.$it = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return this.$it;
            }
        });
        this.f = k0;
        this.g = ((v)this.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedClassDescriptor.DeserializedClassMemberScope.this = deserializedClassDescriptor$DeserializedClassMemberScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                return DeserializedClassDescriptor.DeserializedClassMemberScope.this.b(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.ALL, o.Companion.getALL_NAME_FILTER(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
            }
        });
        this.h = ((v)this.a.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedClassDescriptor.DeserializedClassMemberScope.this = deserializedClassDescriptor$DeserializedClassMemberScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                return DeserializedClassDescriptor.DeserializedClassMemberScope.access$getKotlinTypeRefiner$p(DeserializedClassDescriptor.DeserializedClassMemberScope.this).refineSupertypes(DeserializedClassDescriptor.DeserializedClassMemberScope.access$getClassDescriptor(DeserializedClassDescriptor.DeserializedClassMemberScope.this));
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final void a(ArrayList arrayList0, l l0) {
        A.checkNotNullParameter(arrayList0, "result");
        A.checkNotNullParameter(l0, "nameFilter");
        DeserializedClassDescriptor.EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors0 = DeserializedClassDescriptor.access$getEnumEntries$p(this.i);
        Collection collection0 = deserializedClassDescriptor$EnumEntryClassDescriptors0 == null ? null : deserializedClassDescriptor$EnumEntryClassDescriptors0.all();
        if(collection0 == null) {
            collection0 = h0.emptyList();
        }
        arrayList0.addAll(collection0);
    }

    public static final DeserializedClassDescriptor access$getClassDescriptor(DeserializedClassDescriptor.DeserializedClassMemberScope deserializedClassDescriptor$DeserializedClassMemberScope0) {
        return deserializedClassDescriptor$DeserializedClassMemberScope0.i;
    }

    public static final k access$getKotlinTypeRefiner$p(DeserializedClassDescriptor.DeserializedClassMemberScope deserializedClassDescriptor$DeserializedClassMemberScope0) {
        return deserializedClassDescriptor$DeserializedClassMemberScope0.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final void c(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "functions");
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: ((Collection)this.h.invoke())) {
            arrayList1.addAll(((L)object0).getMemberScope().getContributedFunctions(i0, NoLookupLocation.FOR_ALREADY_TRACKED));
        }
        arrayList0.addAll(this.a.getComponents().getAdditionalClassPartsProvider().getFunctions(i0, this.i));
        this.k(i0, arrayList1, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final void d(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "descriptors");
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: ((Collection)this.h.invoke())) {
            arrayList1.addAll(((L)object0).getMemberScope().getContributedVariables(i0, NoLookupLocation.FOR_ALREADY_TRACKED));
        }
        this.k(i0, arrayList1, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final c e(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        c c0 = DeserializedClassDescriptor.access$getClassId$p(this.i).createNestedClassId(i0);
        A.checkNotNullExpressionValue(c0, "classId.createNestedClassId(name)");
        return c0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final Set f() {
        Iterable iterable0 = DeserializedClassDescriptor.access$getTypeConstructor$p(this.i).getSupertypes();
        Set set0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            Iterable iterable1 = ((L)object0).getMemberScope().getClassifierNames();
            if(iterable1 == null) {
                return null;
            }
            n0.addAll(set0, iterable1);
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final Set g() {
        DeserializedClassDescriptor deserializedClassDescriptor0 = this.i;
        Iterable iterable0 = DeserializedClassDescriptor.access$getTypeConstructor$p(deserializedClassDescriptor0).getSupertypes();
        Set set0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            n0.addAll(set0, ((L)object0).getMemberScope().getFunctionNames());
        }
        ((AbstractCollection)set0).addAll(this.a.getComponents().getAdditionalClassPartsProvider().getFunctionsNames(deserializedClassDescriptor0));
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public h getContributedClassifier(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        DeserializedClassDescriptor.EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors0 = DeserializedClassDescriptor.access$getEnumEntries$p(this.i);
        if(deserializedClassDescriptor$EnumEntryClassDescriptors0 != null) {
            h h0 = deserializedClassDescriptor$EnumEntryClassDescriptors0.findEnumEntry(i0);
            return h0 == null ? super.getContributedClassifier(i0, b0) : h0;
        }
        return super.getContributedClassifier(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return (Collection)this.g.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        return super.getContributedFunctions(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        return super.getContributedVariables(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final Set h() {
        Iterable iterable0 = DeserializedClassDescriptor.access$getTypeConstructor$p(this.i).getSupertypes();
        Set set0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            n0.addAll(set0, ((L)object0).getMemberScope().getVariableNames());
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i
    public final boolean j(m0 m00) {
        A.checkNotNullParameter(m00, "function");
        return this.a.getComponents().getPlatformDependentDeclarationFilter().isFunctionAvailable(this.i, m00);
    }

    public final void k(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0, ArrayList arrayList1) {
        ArrayList arrayList2 = new ArrayList(arrayList1);
        u u0 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)this.a.getComponents().getKotlinTypeChecker()).getOverridingUtil();
        e e0 = new e(arrayList1);
        u0.generateOverridesInFunctionGroup(i0, arrayList0, arrayList2, this.i, e0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public void recordLookup(kotlin.reflect.jvm.internal.impl.name.i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        f8.a.record(this.a.getComponents().getLookupTracker(), b0, this.i, i0);
    }
}

