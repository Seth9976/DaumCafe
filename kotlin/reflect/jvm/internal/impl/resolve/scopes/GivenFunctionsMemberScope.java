package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.a;
import U7.l;
import g8.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.z;

public abstract class GivenFunctionsMemberScope extends p {
    public final f a;
    public final y b;
    public static final z[] c;

    static {
        GivenFunctionsMemberScope.c = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    }

    public GivenFunctionsMemberScope(E e0, f f0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(f0, "containingClass");
        super();
        this.a = f0;
        this.b = ((v)e0).createLazyValue(new a() {
            {
                GivenFunctionsMemberScope.this = givenFunctionsMemberScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                List list0 = GivenFunctionsMemberScope.this.a();
                return s0.plus(list0, GivenFunctionsMemberScope.access$createFakeOverrides(GivenFunctionsMemberScope.this, list0));
            }
        });
    }

    public abstract List a();

    public static final List access$createFakeOverrides(GivenFunctionsMemberScope givenFunctionsMemberScope0, List list0) {
        List list2;
        givenFunctionsMemberScope0.getClass();
        ArrayList arrayList0 = new ArrayList(3);
        Collection collection0 = givenFunctionsMemberScope0.a.getTypeConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "containingClass.typeConstructor.supertypes");
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: collection0) {
            n0.addAll(arrayList1, r.getContributedDescriptors$default(((L)object0).getMemberScope(), null, null, 3, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object1: arrayList1) {
            if(object1 instanceof c) {
                arrayList2.add(object1);
            }
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object2: arrayList2) {
            i i0 = ((c)object2).getName();
            Object object3 = linkedHashMap0.get(i0);
            if(object3 == null) {
                object3 = new ArrayList();
                linkedHashMap0.put(i0, object3);
            }
            ((List)object3).add(object2);
        }
        for(Object object4: linkedHashMap0.entrySet()) {
            i i1 = (i)((Map.Entry)object4).getKey();
            Iterable iterable0 = (List)((Map.Entry)object4).getValue();
            LinkedHashMap linkedHashMap1 = new LinkedHashMap();
            for(Object object5: iterable0) {
                Boolean boolean0 = Boolean.valueOf(((c)object5) instanceof kotlin.reflect.jvm.internal.impl.descriptors.L);
                Object object6 = linkedHashMap1.get(boolean0);
                if(object6 == null) {
                    object6 = new ArrayList();
                    linkedHashMap1.put(boolean0, object6);
                }
                ((List)object6).add(object5);
            }
            for(Object object7: linkedHashMap1.entrySet()) {
                boolean z = ((Boolean)((Map.Entry)object7).getKey()).booleanValue();
                List list1 = (List)((Map.Entry)object7).getValue();
                u u0 = u.DEFAULT;
                if(z) {
                    list2 = new ArrayList();
                    for(Object object8: list0) {
                        if(A.areEqual(((kotlin.reflect.jvm.internal.impl.descriptors.impl.r)(((kotlin.reflect.jvm.internal.impl.descriptors.L)object8))).getName(), i1)) {
                            ((ArrayList)list2).add(object8);
                        }
                    }
                }
                else {
                    list2 = h0.emptyList();
                }
                j j0 = new j(arrayList0, givenFunctionsMemberScope0);
                u0.generateOverridesInFunctionGroup(i1, list1, list2, givenFunctionsMemberScope0.a, j0);
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.a.compact(arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.CALLABLES.getKindMask()) ? ((List)D.getValue(this.b, this, GivenFunctionsMemberScope.c[0])) : h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        Iterable iterable0 = (List)D.getValue(this.b, this, GivenFunctionsMemberScope.c[0]);
        Collection collection0 = new kotlin.reflect.jvm.internal.impl.utils.p();
        for(Object object0: iterable0) {
            if(object0 instanceof m0 && A.areEqual(((kotlin.reflect.jvm.internal.impl.descriptors.impl.r)(((m0)object0))).getName(), i0)) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        Iterable iterable0 = (List)D.getValue(this.b, this, GivenFunctionsMemberScope.c[0]);
        Collection collection0 = new kotlin.reflect.jvm.internal.impl.utils.p();
        for(Object object0: iterable0) {
            if(object0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.h0 && A.areEqual(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0).getName(), i0)) {
                collection0.add(object0);
            }
        }
        return collection0;
    }
}

