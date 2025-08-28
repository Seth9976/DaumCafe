package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import i8.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.c;
import kotlin.reflect.jvm.internal.impl.resolve.e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import r8.a;

public final class p extends q {
    public final g m;
    public final c n;
    public static final int o;

    public p(kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0, g g1, c c0) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(g1, "jClass");
        A.checkNotNullParameter(c0, "ownerDescriptor");
        super(g0);
        this.m = g1;
        this.n = c0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set a(i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final void b(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "result");
        A.checkNotNullParameter(i0, "name");
        ((a)this.a.getComponents().getSyntheticPartsProvider()).generateStaticFunctions(this.a, this.n, i0, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set computeFunctionNames(i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        Set set0 = s0.toMutableSet(((b)this.d.invoke()).getMethodNames());
        c c0 = this.n;
        p p0 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.i.getParentJavaStaticClassScope(c0);
        Set set1 = p0 == null ? null : p0.getFunctionNames();
        if(set1 == null) {
            set1 = T0.emptySet();
        }
        set0.addAll(set1);
        if(((ReflectJavaClass)this.m).isEnum()) {
            set0.addAll(h0.listOf(new kotlin.reflect.jvm.internal.impl.name.i[]{s.ENUM_VALUE_OF, s.ENUM_VALUES}));
        }
        set0.addAll(((a)this.a.getComponents().getSyntheticPartsProvider()).getStaticFunctionNames(this.a, c0));
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public b computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.m, LazyJavaStaticClassScope.computeMemberIndex.1.INSTANCE);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final void d(LinkedHashSet linkedHashSet0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(linkedHashSet0, "result");
        A.checkNotNullParameter(i0, "name");
        c c0 = this.n;
        p p0 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.i.getParentJavaStaticClassScope(c0);
        Set set0 = p0 == null ? T0.emptySet() : s0.toSet(p0.getContributedFunctions(i0, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        u u0 = this.a.getComponents().getErrorReporter();
        kotlin.reflect.jvm.internal.impl.resolve.u u1 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)this.a.getComponents().getKotlinTypeChecker()).getOverridingUtil();
        Collection collection0 = kotlin.reflect.jvm.internal.impl.load.java.components.c.resolveOverridesForStaticMembers(i0, set0, linkedHashSet0, this.n, u0, u1);
        A.checkNotNullExpressionValue(collection0, "resolveOverridesForStati…rridingUtil\n            )");
        linkedHashSet0.addAll(collection0);
        if(((ReflectJavaClass)this.m).isEnum()) {
            if(A.areEqual(i0, s.ENUM_VALUE_OF)) {
                m0 m00 = e.createEnumValueOfMethod(c0);
                A.checkNotNullExpressionValue(m00, "createEnumValueOfMethod(ownerDescriptor)");
                linkedHashSet0.add(m00);
                return;
            }
            if(A.areEqual(i0, s.ENUM_VALUES)) {
                m0 m01 = e.createEnumValuesMethod(c0);
                A.checkNotNullExpressionValue(m01, "createEnumValuesMethod(ownerDescriptor)");
                linkedHashSet0.add(m01);
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.q
    public final void e(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "result");
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        LazyJavaStaticClassScope.computeNonDeclaredProperties.propertiesFromSupertypes.1 lazyJavaStaticClassScope$computeNonDeclaredProperties$propertiesFromSupertypes$10 = new LazyJavaStaticClassScope.computeNonDeclaredProperties.propertiesFromSupertypes.1(i0);
        c c0 = this.n;
        Collection collection0 = f0.listOf(c0);
        o o0 = new o(c0, linkedHashSet0, lazyJavaStaticClassScope$computeNonDeclaredProperties$propertiesFromSupertypes$10);
        kotlin.reflect.jvm.internal.impl.utils.i.dfs(collection0, n.INSTANCE, o0);
        kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0 = this.a;
        if(arrayList0.isEmpty()) {
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            for(Object object0: linkedHashSet0) {
                kotlin.reflect.jvm.internal.impl.descriptors.h0 h00 = p.l(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0));
                Object object1 = linkedHashMap0.get(h00);
                if(object1 == null) {
                    object1 = new ArrayList();
                    linkedHashMap0.put(h00, object1);
                }
                ((List)object1).add(object0);
            }
            ArrayList arrayList1 = new ArrayList();
            for(Object object2: linkedHashMap0.entrySet()) {
                Object object3 = ((Map.Entry)object2).getValue();
                u u2 = g0.getComponents().getErrorReporter();
                kotlin.reflect.jvm.internal.impl.resolve.u u3 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)g0.getComponents().getKotlinTypeChecker()).getOverridingUtil();
                Collection collection2 = kotlin.reflect.jvm.internal.impl.load.java.components.c.resolveOverridesForStaticMembers(i0, ((Collection)object3), arrayList0, this.n, u2, u3);
                A.checkNotNullExpressionValue(collection2, "resolveOverridesForStati…ingUtil\n                )");
                n0.addAll(arrayList1, collection2);
            }
            arrayList0.addAll(arrayList1);
        }
        else {
            u u0 = g0.getComponents().getErrorReporter();
            kotlin.reflect.jvm.internal.impl.resolve.u u1 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)g0.getComponents().getKotlinTypeChecker()).getOverridingUtil();
            Collection collection1 = kotlin.reflect.jvm.internal.impl.load.java.components.c.resolveOverridesForStaticMembers(i0, linkedHashSet0, arrayList0, this.n, u0, u1);
            A.checkNotNullExpressionValue(collection1, "resolveOverridesForStati…ingUtil\n                )");
            arrayList0.addAll(collection1);
        }
        if(((ReflectJavaClass)this.m).isEnum() && A.areEqual(i0, s.ENUM_ENTRIES)) {
            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList0, e.createEnumEntriesProperty(c0));
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set f(i i0) {
        A.checkNotNullParameter(i0, "kindFilter");
        Set set0 = s0.toMutableSet(((b)this.d.invoke()).getFieldNames());
        Collection collection0 = f0.listOf(this.n);
        o o0 = new o(this.n, set0, LazyJavaStaticClassScope.computePropertyNames.1.1.INSTANCE);
        kotlin.reflect.jvm.internal.impl.utils.i.dfs(collection0, n.INSTANCE, o0);
        if(((ReflectJavaClass)this.m).isEnum()) {
            set0.add(s.ENUM_ENTRIES);
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public h getContributedClassifier(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public m getOwnerDescriptor() {
        return this.n;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.h0 l(kotlin.reflect.jvm.internal.impl.descriptors.h0 h00) {
        if(h00.getKind().isReal()) {
            return h00;
        }
        Collection collection0 = h00.getOverriddenDescriptors();
        A.checkNotNullExpressionValue(collection0, "this.overriddenDescriptors");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            A.checkNotNullExpressionValue(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0), "it");
            arrayList0.add(p.l(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0)));
        }
        return (kotlin.reflect.jvm.internal.impl.descriptors.h0)s0.single(s0.distinct(arrayList0));
    }
}

