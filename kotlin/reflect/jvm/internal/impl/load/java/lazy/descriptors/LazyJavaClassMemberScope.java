package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import U7.l;
import Z7.B;
import e8.d;
import i8.g;
import i8.k;
import i8.n;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.U0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.load.java.J;
import kotlin.reflect.jvm.internal.impl.load.java.N;
import kotlin.reflect.jvm.internal.impl.load.java.O;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.components.j;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.b;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.m;
import kotlin.reflect.jvm.internal.impl.load.java.o;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.java.u;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

public final class LazyJavaClassMemberScope extends LazyJavaScope {
    public final f m;
    public final g n;
    public final boolean o;
    public final y p;
    public final y q;
    public final y r;
    public final y s;
    public final x t;

    public LazyJavaClassMemberScope(kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0, f f0, g g1, boolean z, LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(f0, "ownerDescriptor");
        A.checkNotNullParameter(g1, "jClass");
        super(g0, lazyJavaClassMemberScope0);
        this.m = f0;
        this.n = g1;
        this.o = z;
        this.p = ((v)g0.getStorageManager()).createLazyValue(new a(g0) {
            final kotlin.reflect.jvm.internal.impl.load.java.lazy.g $c;

            {
                LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
                this.$c = g0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Collection collection0 = ((ReflectJavaClass)LazyJavaClassMemberScope.access$getJClass$p(LazyJavaClassMemberScope.this)).getConstructors();
                Collection collection1 = new ArrayList(collection0.size());
                for(Object object0: collection0) {
                    ((ArrayList)collection1).add(LazyJavaClassMemberScope.access$resolveConstructor(LazyJavaClassMemberScope.this, ((k)object0)));
                }
                if(((ReflectJavaClass)LazyJavaClassMemberScope.access$getJClass$p(LazyJavaClassMemberScope.this)).isRecord()) {
                    e e0 = LazyJavaClassMemberScope.access$createDefaultRecordConstructor(LazyJavaClassMemberScope.this);
                    String s = Z.computeJvmDescriptor$default(e0, false, false, 2, null);
                    if(!collection1.isEmpty()) {
                        for(Object object1: collection1) {
                            if(!A.areEqual(Z.computeJvmDescriptor$default(((e)object1), false, false, 2, null), s)) {
                                continue;
                            }
                            goto label_18;
                        }
                    }
                    ((ArrayList)collection1).add(e0);
                    ((kotlin.reflect.jvm.internal.impl.load.java.components.g)this.$c.getComponents().getJavaResolverCache()).recordConstructor(LazyJavaClassMemberScope.access$getJClass$p(LazyJavaClassMemberScope.this), e0);
                }
            label_18:
                ((r8.a)this.$c.getComponents().getSyntheticPartsProvider()).generateConstructors(this.$c, LazyJavaClassMemberScope.this.m, ((List)collection1));
                SignatureEnhancement signatureEnhancement0 = this.$c.getComponents().getSignatureEnhancement();
                kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0 = this.$c;
                LazyJavaClassMemberScope lazyJavaClassMemberScope0 = LazyJavaClassMemberScope.this;
                if(collection1.isEmpty()) {
                    collection1 = h0.listOfNotNull(LazyJavaClassMemberScope.access$createDefaultConstructor(lazyJavaClassMemberScope0));
                }
                return s0.toList(signatureEnhancement0.enhanceSignatures(g0, collection1));
            }
        });
        this.q = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return s0.toSet(((ReflectJavaClass)LazyJavaClassMemberScope.access$getJClass$p(LazyJavaClassMemberScope.this)).getInnerClassNames());
            }
        });
        this.r = ((v)g0.getStorageManager()).createLazyValue(new a(this) {
            final kotlin.reflect.jvm.internal.impl.load.java.lazy.g $c;

            {
                this.$c = g0;
                LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return s0.toSet(((r8.a)this.$c.getComponents().getSyntheticPartsProvider()).getNestedClassNames(this.$c, LazyJavaClassMemberScope.this.m));
            }
        });
        this.s = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                Iterable iterable0 = ((ReflectJavaClass)LazyJavaClassMemberScope.access$getJClass$p(LazyJavaClassMemberScope.this)).getFields();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    if(((t)(((n)object0))).isEnumEntry()) {
                        arrayList0.add(object0);
                    }
                }
                Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(arrayList0, 10)), 16));
                for(Object object1: arrayList0) {
                    map0.put(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)(((n)object1))).getName(), object1);
                }
                return map0;
            }
        });
        this.t = ((v)g0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l(g0) {
            final kotlin.reflect.jvm.internal.impl.load.java.lazy.g $c;

            {
                LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
                this.$c = g0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((i)object0));
            }

            public final f invoke(i i0) {
                A.checkNotNullParameter(i0, "name");
                if(((Set)LazyJavaClassMemberScope.access$getNestedClassIndex$p(LazyJavaClassMemberScope.this).invoke()).contains(i0)) {
                    kotlin.reflect.jvm.internal.impl.load.java.n n0 = this.$c.getComponents().getFinder();
                    c c0 = DescriptorUtilsKt.getClassId(LazyJavaClassMemberScope.this.m);
                    A.checkNotNull(c0);
                    c c1 = c0.createNestedClassId(i0);
                    A.checkNotNullExpressionValue(c1, "ownerDescriptor.classId!…createNestedClassId(name)");
                    g g0 = ((d)n0).findClass(new m(c1, null, LazyJavaClassMemberScope.access$getJClass$p(LazyJavaClassMemberScope.this), 2, null));
                    if(g0 != null) {
                        LazyJavaClassDescriptor lazyJavaClassDescriptor0 = new LazyJavaClassDescriptor(this.$c, LazyJavaClassMemberScope.this.m, g0, null, 8, null);
                        ((o)this.$c.getComponents().getJavaClassesTracker()).reportClass(lazyJavaClassDescriptor0);
                        return lazyJavaClassDescriptor0;
                    }
                }
                else if(((Set)LazyJavaClassMemberScope.access$getGeneratedNestedClassNames$p(LazyJavaClassMemberScope.this).invoke()).contains(i0)) {
                    List list0 = f0.createListBuilder();
                    ((r8.a)this.$c.getComponents().getSyntheticPartsProvider()).generateNestedClass(this.$c, LazyJavaClassMemberScope.this.m, i0, list0);
                    List list1 = f0.build(list0);
                    switch(list1.size()) {
                        case 0: {
                            break;
                        }
                        case 1: {
                            return (f)s0.single(list1);
                        }
                        default: {
                            throw new IllegalStateException(("Multiple classes with same name are generated: " + list1).toString());
                        }
                    }
                }
                else {
                    n n1 = (n)((Map)LazyJavaClassMemberScope.access$getEnumEntryIndex$p(LazyJavaClassMemberScope.this).invoke()).get(i0);
                    if(n1 != null) {
                        y y0 = ((v)this.$c.getStorageManager()).createLazyValue(new a() {
                            {
                                LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final Set invoke() {
                                return U0.plus(LazyJavaClassMemberScope.this.getFunctionNames(), LazyJavaClassMemberScope.this.getVariableNames());
                            }
                        });
                        E e0 = this.$c.getStorageManager();
                        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1 = kotlin.reflect.jvm.internal.impl.load.java.lazy.e.resolveAnnotations(this.$c, n1);
                        h8.a a0 = ((e8.o)this.$c.getComponents().getSourceElementFactory()).source(n1);
                        return kotlin.reflect.jvm.internal.impl.descriptors.impl.A.create(e0, LazyJavaClassMemberScope.this.m, i0, y0, i1, a0);
                    }
                }
                return null;
            }
        });
    }

    public LazyJavaClassMemberScope(kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0, f f0, g g1, boolean z, LazyJavaClassMemberScope lazyJavaClassMemberScope0, int v, s s0) {
        if((v & 16) != 0) {
            lazyJavaClassMemberScope0 = null;
        }
        this(g0, f0, g1, z, lazyJavaClassMemberScope0);
    }

    public final boolean A(m0 m00) {
        i i0 = ((r)m00).getName();
        A.checkNotNullExpressionValue(i0, "function.name");
        Iterable iterable0 = J.getPropertyNamesCandidatesByAccessorName(i0);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                Iterable iterable1 = this.y(((i)object0));
                if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                    for(Object object1: iterable1) {
                        kotlin.reflect.jvm.internal.impl.descriptors.h0 h00 = (kotlin.reflect.jvm.internal.impl.descriptors.h0)object1;
                        if(!this.s(h00, new LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass.1.1.1(m00, this))) {
                            continue;
                        }
                        if(!h00.isVar()) {
                            String s = ((r)m00).getName().asString();
                            A.checkNotNullExpressionValue(s, "function.name.asString()");
                            if(!kotlin.reflect.jvm.internal.impl.load.java.E.isSetterName(s)) {
                                return false;
                            }
                            continue;
                        }
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        i i1 = ((r)m00).getName();
        A.checkNotNullExpressionValue(i1, "name");
        i i2 = N.Companion.getBuiltinFunctionNamesByJvmName(i1);
        if(i2 != null) {
            LinkedHashSet linkedHashSet0 = this.x(i2);
            ArrayList arrayList0 = new ArrayList();
            for(Object object2: linkedHashSet0) {
                if(SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName(((m0)object2))) {
                    arrayList0.add(object2);
                }
            }
            if(!arrayList0.isEmpty()) {
                K k0 = m00.newCopyBuilder();
                k0.setName(i2);
                k0.setSignatureChange();
                k0.setPreserveSourceElement();
                L l0 = k0.build();
                A.checkNotNull(l0);
                if(!arrayList0.isEmpty()) {
                    for(Object object3: arrayList0) {
                        L l1 = BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(((m0)object3)) ? ((b0)(((m0)l0))).getOriginal() : ((m0)l0);
                        A.checkNotNullExpressionValue(l1, "if (superDescriptor.isRe…iginal else subDescriptor");
                        if(LazyJavaClassMemberScope.t(l1, ((m0)object3))) {
                            return false;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
            }
        }
        i i3 = ((r)m00).getName();
        A.checkNotNullExpressionValue(i3, "name");
        if(BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(i3)) {
            i i4 = ((r)m00).getName();
            A.checkNotNullExpressionValue(i4, "name");
            LinkedHashSet linkedHashSet1 = this.x(i4);
            ArrayList arrayList1 = new ArrayList();
            for(Object object4: linkedHashSet1) {
                L l2 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(((m0)object4));
                if(l2 != null) {
                    arrayList1.add(l2);
                }
            }
            if(!arrayList1.isEmpty()) {
                for(Object object5: arrayList1) {
                    if(LazyJavaClassMemberScope.z(m00, ((L)object5))) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        m0 m01 = LazyJavaClassMemberScope.r(m00);
        if(m01 != null) {
            i i5 = ((r)m00).getName();
            A.checkNotNullExpressionValue(i5, "name");
            LinkedHashSet linkedHashSet2 = this.x(i5);
            if(!linkedHashSet2.isEmpty()) {
                for(Object object6: linkedHashSet2) {
                    if(((m0)object6).isSuspend() && LazyJavaClassMemberScope.t(m01, ((m0)object6))) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set a(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        return U0.plus(((Set)this.q.invoke()), ((Map)this.s.invoke()).keySet());
    }

    public static final e access$createDefaultConstructor(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        List list0;
        g g0 = lazyJavaClassMemberScope0.n;
        boolean z = ((ReflectJavaClass)g0).isAnnotationType();
        if(!((ReflectJavaClass)g0).isInterface() && ((ReflectJavaClass)g0).hasDefaultConstructor() || z) {
            kotlin.reflect.jvm.internal.impl.load.java.lazy.g g1 = lazyJavaClassMemberScope0.a;
            h8.a a0 = ((e8.o)g1.getComponents().getSourceElementFactory()).source(g0);
            f f0 = lazyJavaClassMemberScope0.m;
            b b0 = b.createJavaConstructor(f0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), true, a0);
            A.checkNotNullExpressionValue(b0, "createJavaConstructor(\n ….source(jClass)\n        )");
            if(z) {
                Collection collection0 = ((ReflectJavaClass)g0).getMethods();
                list0 = new ArrayList(collection0.size());
                kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a1 = kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, true, false, null, 6, null);
                ArrayList arrayList0 = new ArrayList();
                ArrayList arrayList1 = new ArrayList();
                for(Object object0: collection0) {
                    if(A.areEqual(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)(((i8.r)object0))).getName(), F.DEFAULT_ANNOTATION_MEMBER_NAME)) {
                        arrayList0.add(object0);
                    }
                    else {
                        arrayList1.add(object0);
                    }
                }
                Pair pair0 = new Pair(arrayList0, arrayList1);
                List list1 = (List)pair0.component1();
                Object object1 = pair0.component2();
                list1.size();
                Object object2 = s0.firstOrNull(list1);
                if(((i8.r)object2) != null) {
                    i8.x x0 = ((w)(((i8.r)object2))).getReturnType();
                    Pair pair1 = x0 instanceof i8.f ? new Pair(g1.getTypeResolver().transformArrayType(((i8.f)x0), a1, true), g1.getTypeResolver().transformJavaType(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n)(((i8.f)x0))).getComponentType(), a1)) : new Pair(g1.getTypeResolver().transformJavaType(x0, a1), null);
                    lazyJavaClassMemberScope0.l(((ArrayList)list0), b0, 0, ((i8.r)object2), ((kotlin.reflect.jvm.internal.impl.types.L)pair1.component1()), ((kotlin.reflect.jvm.internal.impl.types.L)pair1.component2()));
                }
                int v = 0;
                for(Object object3: ((List)object1)) {
                    lazyJavaClassMemberScope0.l(((ArrayList)list0), b0, v + (((i8.r)object2) == null ? 0 : 1), ((w)(((i8.r)object3))), g1.getTypeResolver().transformJavaType(((w)(((i8.r)object3))).getReturnType(), a1), null);
                    ++v;
                }
            }
            else {
                list0 = Collections.emptyList();
            }
            b0.setHasSynthesizedParameterNames(false);
            G g2 = f0.getVisibility();
            A.checkNotNullExpressionValue(g2, "classDescriptor.visibility");
            if(A.areEqual(g2, u.PROTECTED_STATIC_VISIBILITY)) {
                g2 = u.PROTECTED_AND_PACKAGE;
                A.checkNotNullExpressionValue(g2, "PROTECTED_AND_PACKAGE");
            }
            b0.initialize(list0, g2);
            b0.setHasStableParameterNames(true);
            b0.setReturnType(f0.getDefaultType());
            ((kotlin.reflect.jvm.internal.impl.load.java.components.g)g1.getComponents().getJavaResolverCache()).recordConstructor(g0, b0);
            return b0;
        }
        return null;
    }

    public static final e access$createDefaultRecordConstructor(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        lazyJavaClassMemberScope0.getClass();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0 = lazyJavaClassMemberScope0.a;
        h8.a a0 = ((e8.o)g0.getComponents().getSourceElementFactory()).source(lazyJavaClassMemberScope0.n);
        f f0 = lazyJavaClassMemberScope0.m;
        e e0 = b.createJavaConstructor(f0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), true, a0);
        A.checkNotNullExpressionValue(e0, "createJavaConstructor(\n ….source(jClass)\n        )");
        Collection collection0 = ((ReflectJavaClass)lazyJavaClassMemberScope0.n).getRecordComponents();
        ArrayList arrayList0 = new ArrayList(collection0.size());
        kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a1 = kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, false, false, null, 6, null);
        int v = 0;
        for(Object object0: collection0) {
            kotlin.reflect.jvm.internal.impl.types.L l0 = g0.getTypeResolver().transformJavaType(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.A)(((i8.w)object0))).getType(), a1);
            kotlin.reflect.jvm.internal.impl.types.L l1 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.A)(((i8.w)object0))).isVararg() ? g0.getComponents().getModule().getBuiltIns().getArrayElementType(l0) : null;
            i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.A)(((i8.w)object0))).getName();
            h8.a a2 = ((e8.o)g0.getComponents().getSourceElementFactory()).source(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.A)(((i8.w)object0))));
            arrayList0.add(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i0(e0, null, v, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0, l0, false, false, false, l1, a2));
            ++v;
        }
        ((b)e0).setHasSynthesizedParameterNames(false);
        G g1 = f0.getVisibility();
        A.checkNotNullExpressionValue(g1, "classDescriptor.visibility");
        if(A.areEqual(g1, u.PROTECTED_STATIC_VISIBILITY)) {
            g1 = u.PROTECTED_AND_PACKAGE;
            A.checkNotNullExpressionValue(g1, "PROTECTED_AND_PACKAGE");
        }
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.n)e0).initialize(arrayList0, g1);
        ((b)e0).setHasStableParameterNames(false);
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).setReturnType(f0.getDefaultType());
        return e0;
    }

    public static final y access$getEnumEntryIndex$p(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        return lazyJavaClassMemberScope0.s;
    }

    public static final y access$getGeneratedNestedClassNames$p(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        return lazyJavaClassMemberScope0.r;
    }

    public static final g access$getJClass$p(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        return lazyJavaClassMemberScope0.n;
    }

    public static final y access$getNestedClassIndex$p(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        return lazyJavaClassMemberScope0.q;
    }

    public static final b access$resolveConstructor(LazyJavaClassMemberScope lazyJavaClassMemberScope0, k k0) {
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = kotlin.reflect.jvm.internal.impl.load.java.lazy.e.resolveAnnotations(lazyJavaClassMemberScope0.a, k0);
        h8.a a0 = ((e8.o)lazyJavaClassMemberScope0.a.getComponents().getSourceElementFactory()).source(k0);
        f f0 = lazyJavaClassMemberScope0.m;
        b b0 = b.createJavaConstructor(f0, i0, false, a0);
        A.checkNotNullExpressionValue(b0, "createJavaConstructor(\n …ce(constructor)\n        )");
        int v = f0.getDeclaredTypeParameters().size();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0 = ContextKt.childForMethod(lazyJavaClassMemberScope0.a, b0, k0, v);
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m m0 = LazyJavaScope.k(g0, b0, ((q)k0).getValueParameters());
        List list0 = f0.getDeclaredTypeParameters();
        A.checkNotNullExpressionValue(list0, "classDescriptor.declaredTypeParameters");
        Iterable iterable0 = ((q)k0).getTypeParameters();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            v0 v00 = g0.getTypeParameterResolver().resolveTypeParameter(((i8.y)object0));
            A.checkNotNull(v00);
            arrayList0.add(v00);
        }
        List list1 = s0.plus(list0, arrayList0);
        b0.initialize(m0.getDescriptors(), O.toDescriptorVisibility(((q)k0).getVisibility()), list1);
        b0.setHasStableParameterNames(false);
        b0.setHasSynthesizedParameterNames(m0.getHasSynthesizedNames());
        b0.setReturnType(f0.getDefaultType());
        ((kotlin.reflect.jvm.internal.impl.load.java.components.g)g0.getComponents().getJavaResolverCache()).recordConstructor(((q)k0), b0);
        return b0;
    }

    public static final Collection access$searchMethodsByNameWithoutBuiltinMagic(LazyJavaClassMemberScope lazyJavaClassMemberScope0, i i0) {
        Iterable iterable0 = ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)lazyJavaClassMemberScope0.d.invoke()).findMethodsByName(i0);
        Collection collection0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            ((ArrayList)collection0).add(lazyJavaClassMemberScope0.j(((i8.r)object0)));
        }
        return collection0;
    }

    public static final Collection access$searchMethodsInSupertypesWithoutBuiltinMagic(LazyJavaClassMemberScope lazyJavaClassMemberScope0, i i0) {
        LinkedHashSet linkedHashSet0 = lazyJavaClassMemberScope0.x(i0);
        Collection collection0 = new ArrayList();
        for(Object object0: linkedHashSet0) {
            if(!SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName(((m0)object0)) && BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(((m0)object0)) == null) {
                ((ArrayList)collection0).add(object0);
            }
        }
        return collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final void b(i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "result");
        A.checkNotNullParameter(i0, "name");
        boolean z = ((ReflectJavaClass)this.n).isRecord();
        f f0 = this.m;
        kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0 = this.a;
        if(z) {
            y y0 = this.d;
            if(((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)y0.invoke()).findRecordComponentByName(i0) != null) {
                if(!arrayList0.isEmpty()) {
                    for(Object object0: arrayList0) {
                        if(!((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)(((m0)object0))).getValueParameters().isEmpty()) {
                            continue;
                        }
                        ((r8.a)g0.getComponents().getSyntheticPartsProvider()).generateMethods(g0, f0, i0, arrayList0);
                        return;
                    }
                }
                i8.w w0 = ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)y0.invoke()).findRecordComponentByName(i0);
                A.checkNotNull(w0);
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.f f1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.f.createJavaMethod(f0, kotlin.reflect.jvm.internal.impl.load.java.lazy.e.resolveAnnotations(g0, w0), ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)w0).getName(), ((e8.o)g0.getComponents().getSourceElementFactory()).source(w0), true);
                A.checkNotNullExpressionValue(f1, "createJavaMethod(\n      …omponent), true\n        )");
                kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a0 = kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, false, false, null, 6, null);
                kotlin.reflect.jvm.internal.impl.types.L l0 = g0.getTypeResolver().transformJavaType(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.A)w0).getType(), a0);
                f1.initialize(null, kotlin.reflect.jvm.internal.impl.resolve.f.getDispatchReceiverParameterIfNeeded(f0), h0.emptyList(), h0.emptyList(), h0.emptyList(), l0, Modality.Companion.convertFromFlags(false, false, true), kotlin.reflect.jvm.internal.impl.descriptors.F.PUBLIC, null);
                f1.setParameterNamesStatus(false, false);
                ((kotlin.reflect.jvm.internal.impl.load.java.components.g)g0.getComponents().getJavaResolverCache()).recordMethod(w0, f1);
                arrayList0.add(f1);
            }
        }
        ((r8.a)g0.getComponents().getSyntheticPartsProvider()).generateMethods(g0, f0, i0, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public Set computeFunctionNames(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        f f0 = this.m;
        Collection collection0 = f0.getTypeConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "ownerDescriptor.typeConstructor.supertypes");
        Set set0 = new LinkedHashSet();
        for(Object object0: collection0) {
            n0.addAll(set0, ((kotlin.reflect.jvm.internal.impl.types.L)object0).getMemberScope().getFunctionNames());
        }
        ((AbstractCollection)set0).addAll(((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)this.d.invoke()).getMethodNames());
        ((AbstractCollection)set0).addAll(((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)this.d.invoke()).getRecordComponentNames());
        ((AbstractCollection)set0).addAll(this.a(i0, l0));
        ((AbstractCollection)set0).addAll(((r8.a)this.a.getComponents().getSyntheticPartsProvider()).getMethodNames(this.a, f0));
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.n, LazyJavaClassMemberScope.computeMemberIndex.1.INSTANCE);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final void d(LinkedHashSet linkedHashSet0, i i0) {
        A.checkNotNullParameter(linkedHashSet0, "result");
        A.checkNotNullParameter(i0, "name");
        LinkedHashSet linkedHashSet1 = this.x(i0);
        if(!N.Companion.getSameAsRenamedInJvmBuiltin(i0) && !BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(i0)) {
            if(!linkedHashSet1.isEmpty()) {
                for(Object object0: linkedHashSet1) {
                    if(!((L)object0).isSuspend()) {
                        continue;
                    }
                    goto label_19;
                }
            }
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: linkedHashSet1) {
                if(this.A(((m0)object1))) {
                    arrayList0.add(object1);
                }
            }
            this.m(linkedHashSet0, i0, arrayList0, false);
            return;
        }
    label_19:
        kotlin.reflect.jvm.internal.impl.utils.t t0 = kotlin.reflect.jvm.internal.impl.utils.t.Companion.create();
        kotlin.reflect.jvm.internal.impl.resolve.u u0 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)this.a.getComponents().getKotlinTypeChecker()).getOverridingUtil();
        Collection collection0 = kotlin.reflect.jvm.internal.impl.load.java.components.c.resolveOverridesForNonStaticMembers(i0, linkedHashSet1, h0.emptyList(), this.m, kotlin.reflect.jvm.internal.impl.serialization.deserialization.u.DO_NOTHING, u0);
        A.checkNotNullExpressionValue(collection0, "resolveOverridesForNonSt….overridingUtil\n        )");
        this.n(i0, linkedHashSet0, collection0, linkedHashSet0, new LazyJavaClassMemberScope.computeNonDeclaredFunctions.3(this));
        this.n(i0, linkedHashSet0, collection0, t0, new LazyJavaClassMemberScope.computeNonDeclaredFunctions.4(this));
        ArrayList arrayList1 = new ArrayList();
        for(Object object2: linkedHashSet1) {
            if(this.A(((m0)object2))) {
                arrayList1.add(object2);
            }
        }
        this.m(linkedHashSet0, i0, s0.plus(arrayList1, t0), true);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final void e(i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arrayList0, "result");
        kotlin.reflect.jvm.internal.impl.load.java.lazy.g g0 = this.a;
        if(((ReflectJavaClass)this.n).isAnnotationType()) {
            i8.r r0 = (i8.r)s0.singleOrNull(((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)this.d.invoke()).findMethodsByName(i0));
            if(r0 != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1 = kotlin.reflect.jvm.internal.impl.load.java.lazy.e.resolveAnnotations(g0, r0);
                G g1 = O.toDescriptorVisibility(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getVisibility());
                i i2 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getName();
                h8.a a0 = ((e8.o)g0.getComponents().getSourceElementFactory()).source(r0);
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.g g2 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.create(this.m, i1, Modality.FINAL, g1, false, i2, a0, false);
                A.checkNotNullExpressionValue(g2, "create(\n            owne…inal = */ false\n        )");
                Y y0 = kotlin.reflect.jvm.internal.impl.resolve.e.createDefaultGetter(g2, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY());
                A.checkNotNullExpressionValue(y0, "createDefaultGetter(prop…iptor, Annotations.EMPTY)");
                g2.initialize(y0, null);
                kotlin.reflect.jvm.internal.impl.types.L l0 = LazyJavaScope.c(r0, ContextKt.childForMethod$default(this.a, g2, r0, 0, 4, null));
                g2.setType(l0, h0.emptyList(), kotlin.reflect.jvm.internal.impl.resolve.f.getDispatchReceiverParameterIfNeeded(this.m), null, h0.emptyList());
                y0.initialize(l0);
                arrayList0.add(g2);
            }
        }
        Set set0 = this.y(i0);
        if(set0.isEmpty()) {
            return;
        }
        kotlin.reflect.jvm.internal.impl.utils.t t0 = kotlin.reflect.jvm.internal.impl.utils.t.Companion.create();
        kotlin.reflect.jvm.internal.impl.utils.t t1 = kotlin.reflect.jvm.internal.impl.utils.t.Companion.create();
        this.o(set0, arrayList0, t0, new LazyJavaClassMemberScope.computeNonDeclaredProperties.1(this));
        this.o(U0.minus(set0, t0), t1, null, new LazyJavaClassMemberScope.computeNonDeclaredProperties.2(this));
        Collection collection0 = U0.plus(set0, t1);
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.u u0 = g0.getComponents().getErrorReporter();
        kotlin.reflect.jvm.internal.impl.resolve.u u1 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)g0.getComponents().getKotlinTypeChecker()).getOverridingUtil();
        Collection collection1 = kotlin.reflect.jvm.internal.impl.load.java.components.c.resolveOverridesForNonStaticMembers(i0, collection0, arrayList0, this.m, u0, u1);
        A.checkNotNullExpressionValue(collection1, "resolveOverridesForNonSt…rridingUtil\n            )");
        arrayList0.addAll(collection1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set f(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0) {
        A.checkNotNullParameter(i0, "kindFilter");
        if(((ReflectJavaClass)this.n).isAnnotationType()) {
            return this.getFunctionNames();
        }
        Set set0 = new LinkedHashSet(((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b)this.d.invoke()).getFieldNames());
        Collection collection0 = this.m.getTypeConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "ownerDescriptor.typeConstructor.supertypes");
        for(Object object0: collection0) {
            n0.addAll(set0, ((kotlin.reflect.jvm.internal.impl.types.L)object0).getMemberScope().getVariableNames());
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final k0 g() {
        return kotlin.reflect.jvm.internal.impl.resolve.f.getDispatchReceiverParameterIfNeeded(this.m);
    }

    public final y getConstructors$descriptors_jvm() {
        return this.p;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public h getContributedClassifier(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        LazyJavaClassMemberScope lazyJavaClassMemberScope0 = (LazyJavaClassMemberScope)this.b;
        if(lazyJavaClassMemberScope0 != null) {
            x x0 = lazyJavaClassMemberScope0.t;
            if(x0 != null) {
                h h0 = (f)x0.invoke(i0);
                return h0 == null ? ((h)this.t.invoke(i0)) : h0;
            }
        }
        return (h)this.t.invoke(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public Collection getContributedFunctions(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        return super.getContributedFunctions(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public Collection getContributedVariables(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.recordLookup(i0, b0);
        return super.getContributedVariables(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public kotlin.reflect.jvm.internal.impl.descriptors.m getOwnerDescriptor() {
        return this.m;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final boolean h(kotlin.reflect.jvm.internal.impl.load.java.descriptors.f f0) {
        A.checkNotNullParameter(f0, "<this>");
        return ((ReflectJavaClass)this.n).isAnnotationType() ? false : this.A(f0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.l i(i8.r r0, ArrayList arrayList0, kotlin.reflect.jvm.internal.impl.types.L l0, List list0) {
        A.checkNotNullParameter(r0, "method");
        A.checkNotNullParameter(arrayList0, "methodTypeParameters");
        A.checkNotNullParameter(l0, "returnType");
        A.checkNotNullParameter(list0, "valueParameters");
        j j0 = ((kotlin.reflect.jvm.internal.impl.load.java.components.i)this.a.getComponents().getSignaturePropagator()).resolvePropagatedSignature(r0, this.m, l0, null, list0, arrayList0);
        A.checkNotNullExpressionValue(j0, "c.components.signaturePr…dTypeParameters\n        )");
        kotlin.reflect.jvm.internal.impl.types.L l1 = j0.getReturnType();
        A.checkNotNullExpressionValue(l1, "propagated.returnType");
        List list1 = j0.getValueParameters();
        A.checkNotNullExpressionValue(list1, "propagated.valueParameters");
        List list2 = j0.getTypeParameters();
        A.checkNotNullExpressionValue(list2, "propagated.typeParameters");
        List list3 = j0.getErrors();
        A.checkNotNullExpressionValue(list3, "propagated.errors");
        return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.l(l1, j0.getReceiverType(), list1, list2, j0.hasStableParameterNames(), list3);
    }

    public final void l(ArrayList arrayList0, b b0, int v, i8.r r0, kotlin.reflect.jvm.internal.impl.types.L l0, kotlin.reflect.jvm.internal.impl.types.L l1) {
        i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getName();
        kotlin.reflect.jvm.internal.impl.types.L l2 = R0.makeNotNullable(l0);
        A.checkNotNullExpressionValue(l2, "makeNotNullable(returnType)");
        boolean z = ((w)r0).getHasAnnotationParameterDefaultValue();
        arrayList0.add(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i0(b0, null, v, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0, l2, z, false, false, (l1 == null ? null : R0.makeNotNullable(l1)), ((e8.o)this.a.getComponents().getSourceElementFactory()).source(r0)));
    }

    public final void m(LinkedHashSet linkedHashSet0, i i0, Collection collection0, boolean z) {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.u u0 = this.a.getComponents().getErrorReporter();
        kotlin.reflect.jvm.internal.impl.resolve.u u1 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)this.a.getComponents().getKotlinTypeChecker()).getOverridingUtil();
        Collection collection1 = kotlin.reflect.jvm.internal.impl.load.java.components.c.resolveOverridesForNonStaticMembers(i0, collection0, linkedHashSet0, this.m, u0, u1);
        A.checkNotNullExpressionValue(collection1, "resolveOverridesForNonSt….overridingUtil\n        )");
        if(!z) {
            linkedHashSet0.addAll(collection1);
            return;
        }
        List list0 = s0.plus(linkedHashSet0, collection1);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(collection1, 10));
        for(Object object0: collection1) {
            m0 m00 = (m0)object0;
            m0 m01 = (m0)SpecialBuiltinMembers.getOverriddenSpecialBuiltin(m00);
            if(m01 == null) {
                A.checkNotNullExpressionValue(m00, "resolvedOverride");
            }
            else {
                A.checkNotNullExpressionValue(m00, "resolvedOverride");
                m00 = LazyJavaClassMemberScope.q(m00, m01, list0);
            }
            arrayList0.add(m00);
        }
        linkedHashSet0.addAll(arrayList0);
    }

    public final void n(i i0, LinkedHashSet linkedHashSet0, Collection collection0, AbstractSet abstractSet0, l l0) {
        Object object6;
        m0 m03;
        Iterator iterator0 = collection0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = null;
            Object object1 = iterator0.next();
            m0 m00 = (m0)object1;
            m0 m01 = (m0)SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(m00);
            Object object2 = null;
            if(m01 != null) {
                String s = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(m01);
                A.checkNotNull(s);
                i i1 = i.identifier(s);
                A.checkNotNullExpressionValue(i1, "identifier(nameInJava)");
                for(Object object3: ((Collection)l0.invoke(i1))) {
                    K k0 = ((m0)object3).newCopyBuilder();
                    k0.setName(i0);
                    k0.setSignatureChange();
                    k0.setPreserveSourceElement();
                    L l1 = k0.build();
                    A.checkNotNull(l1);
                    m0 m02 = (m0)l1;
                    L l2 = BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(m01) ? ((b0)m02).getOriginal() : m02;
                    A.checkNotNullExpressionValue(l2, "if (superDescriptor.isRe…iginal else subDescriptor");
                    if(LazyJavaClassMemberScope.t(l2, m01)) {
                        object0 = LazyJavaClassMemberScope.q(m02, m01, linkedHashSet0);
                        break;
                    }
                }
            }
            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(abstractSet0, object0);
            L l3 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(m00);
            if(l3 == null) {
                object6 = null;
            }
            else {
                i i2 = ((r)l3).getName();
                A.checkNotNullExpressionValue(i2, "overridden.name");
                for(Object object4: ((Iterable)l0.invoke(i2))) {
                    if(!LazyJavaClassMemberScope.z(((m0)object4), l3)) {
                        continue;
                    }
                    goto label_40;
                }
                object4 = null;
            label_40:
                if(((m0)object4) == null) {
                    m03 = null;
                }
                else {
                    K k1 = ((m0)object4).newCopyBuilder();
                    List list0 = l3.getValueParameters();
                    A.checkNotNullExpressionValue(list0, "overridden.valueParameters");
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                    for(Object object5: list0) {
                        arrayList0.add(((j0)(((z0)object5))).getType());
                    }
                    List list1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)(((m0)object4))).getValueParameters();
                    A.checkNotNullExpressionValue(list1, "override.valueParameters");
                    k1.setValueParameters(kotlin.reflect.jvm.internal.impl.load.java.descriptors.i.copyValueParameters(arrayList0, list1, l3));
                    k1.setSignatureChange();
                    k1.setPreserveSourceElement();
                    k1.putUserData(kotlin.reflect.jvm.internal.impl.load.java.descriptors.f.HAS_ERASED_VALUE_PARAMETERS, Boolean.TRUE);
                    m03 = (m0)k1.build();
                }
                if(m03 != null) {
                    if(!this.A(m03)) {
                        m03 = null;
                    }
                    if(m03 != null) {
                        object6 = LazyJavaClassMemberScope.q(m03, l3, linkedHashSet0);
                    }
                }
            }
            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(abstractSet0, object6);
            if(m00.isSuspend()) {
                i i3 = ((r)m00).getName();
                A.checkNotNullExpressionValue(i3, "descriptor.name");
                for(Object object7: ((Iterable)l0.invoke(i3))) {
                    m0 m04 = LazyJavaClassMemberScope.r(((m0)object7));
                    if(m04 == null || !LazyJavaClassMemberScope.t(m04, m00)) {
                        m04 = null;
                    }
                    if(m04 != null) {
                        object2 = m04;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(abstractSet0, object2);
        }
    }

    public final void o(Set set0, AbstractCollection abstractCollection0, kotlin.reflect.jvm.internal.impl.utils.t t0, l l0) {
        Y y1;
        m0 m01;
        for(Object object0: set0) {
            kotlin.reflect.jvm.internal.impl.descriptors.h0 h00 = (kotlin.reflect.jvm.internal.impl.descriptors.h0)object0;
            Object object1 = null;
            if(this.s(h00, l0)) {
                m0 m00 = this.v(h00, l0);
                A.checkNotNull(m00);
                if(h00.isVar()) {
                    m01 = LazyJavaClassMemberScope.w(h00, l0);
                    A.checkNotNull(m01);
                }
                else {
                    m01 = null;
                }
                if(m01 != null) {
                    ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01).getModality();
                    ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).getModality();
                }
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.d d0 = new kotlin.reflect.jvm.internal.impl.load.java.descriptors.d(this.m, m00, m01, h00);
                kotlin.reflect.jvm.internal.impl.types.L l1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).getReturnType();
                A.checkNotNull(l1);
                d0.setType(l1, h0.emptyList(), kotlin.reflect.jvm.internal.impl.resolve.f.getDispatchReceiverParameterIfNeeded(this.m), null, h0.emptyList());
                Y y0 = kotlin.reflect.jvm.internal.impl.resolve.e.createGetter(d0, ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)m00).getAnnotations(), false, false, false, ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)m00).getSource());
                y0.setInitialSignatureDescriptor(m00);
                y0.initialize(d0.getType());
                A.checkNotNullExpressionValue(y0, "createGetter(\n          …escriptor.type)\n        }");
                if(m01 != null) {
                    List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01).getValueParameters();
                    A.checkNotNullExpressionValue(list0, "setterMethod.valueParameters");
                    z0 z00 = (z0)s0.firstOrNull(list0);
                    if(z00 == null) {
                        throw new AssertionError("No parameter found for " + m01);
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.impl.Z z0 = kotlin.reflect.jvm.internal.impl.resolve.e.createSetter(d0, ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)m01).getAnnotations(), ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)z00).getAnnotations(), false, false, false, ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01).getVisibility(), ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)m01).getSource());
                    z0.setInitialSignatureDescriptor(m01);
                    object1 = z0;
                }
                y1 = y0;
                d0.initialize(y1, ((kotlin.reflect.jvm.internal.impl.descriptors.j0)object1));
                object1 = d0;
            }
            if(object1 != null) {
                abstractCollection0.add(object1);
                if(t0 == null) {
                    break;
                }
                t0.add(h00);
                return;
            }
            if(false) {
                break;
            }
        }
    }

    public final Collection p() {
        f f0 = this.m;
        if(this.o) {
            Collection collection0 = f0.getTypeConstructor().getSupertypes();
            A.checkNotNullExpressionValue(collection0, "ownerDescriptor.typeConstructor.supertypes");
            return collection0;
        }
        return ((kotlin.reflect.jvm.internal.impl.types.checker.q)this.a.getComponents().getKotlinTypeChecker()).getKotlinTypeRefiner().refineSupertypes(f0);
    }

    public static m0 q(m0 m00, L l0, Collection collection0) {
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
            for(Object object0: collection0) {
                m0 m01 = (m0)object0;
                if(!A.areEqual(m00, m01) && ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01).getInitialSignatureDescriptor() == null && LazyJavaClassMemberScope.t(m01, l0)) {
                    L l1 = m00.newCopyBuilder().setHiddenToOvercomeSignatureClash().build();
                    A.checkNotNull(l1);
                    return (m0)l1;
                }
                if(false) {
                    break;
                }
            }
        }
        return m00;
    }

    public static m0 r(m0 m00) {
        Object object0;
        List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).getValueParameters();
        A.checkNotNullExpressionValue(list0, "valueParameters");
        z0 z00 = (z0)s0.lastOrNull(list0);
        if(z00 != null) {
            h h0 = ((j0)z00).getType().getConstructor().getDeclarationDescriptor();
            if(h0 == null) {
                object0 = null;
            }
            else {
                kotlin.reflect.jvm.internal.impl.name.f f0 = DescriptorUtilsKt.getFqNameUnsafe(h0);
                if(f0 == null) {
                    object0 = null;
                }
                else {
                    if(!f0.isSafe()) {
                        f0 = null;
                    }
                    object0 = f0 == null ? null : f0.toSafe();
                }
            }
            if(!A.areEqual(object0, kotlin.reflect.jvm.internal.impl.builtins.s.CONTINUATION_INTERFACE_FQ_NAME)) {
                z00 = null;
            }
            if(z00 != null) {
                K k0 = m00.newCopyBuilder();
                List list1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).getValueParameters();
                A.checkNotNullExpressionValue(list1, "valueParameters");
                m0 m01 = (m0)k0.setValueParameters(s0.dropLast(list1, 1)).setReturnType(((E0)((j0)z00).getType().getArguments().get(0)).getType()).build();
                if(((b0)m01) != null) {
                    ((b0)m01).setSuspend(true);
                }
                return m01;
            }
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public void recordLookup(i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        f8.a.record(this.a.getComponents().getLookupTracker(), b0, this.m, i0);
    }

    public final boolean s(kotlin.reflect.jvm.internal.impl.descriptors.h0 h00, l l0) {
        if(kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.c.isJavaField(h00)) {
            return false;
        }
        m0 m00 = this.v(h00, l0);
        m0 m01 = LazyJavaClassMemberScope.w(h00, l0);
        if(m00 == null) {
            return false;
        }
        return h00.isVar() ? m01 != null && ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01).getModality() == ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).getModality() : true;
    }

    public static boolean t(L l0, L l1) {
        OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0 = kotlin.reflect.jvm.internal.impl.resolve.u.DEFAULT.isOverridableByWithoutExternalConditions(l1, l0, true).getResult();
        A.checkNotNullExpressionValue(overridingUtil$OverrideCompatibilityInfo$Result0, "DEFAULT.isOverridableByW…iptor, this, true).result");
        return overridingUtil$OverrideCompatibilityInfo$Result0 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !kotlin.reflect.jvm.internal.impl.load.java.w.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(l1, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public String toString() {
        return "Lazy Java member scope for " + ((ReflectJavaClass)this.n).getFqName();
    }

    public static m0 u(kotlin.reflect.jvm.internal.impl.descriptors.h0 h00, String s, l l0) {
        m0 m00;
        i i0 = i.identifier(s);
        A.checkNotNullExpressionValue(i0, "identifier(getterName)");
        Iterator iterator0 = ((Iterable)l0.invoke(i0)).iterator();
        do {
            m00 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            m0 m01 = (m0)object0;
            kotlin.reflect.jvm.internal.impl.descriptors.impl.F f0 = (kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01;
            if(f0.getValueParameters().size() == 0) {
                kotlin.reflect.jvm.internal.impl.types.L l1 = f0.getReturnType();
                if((l1 == null ? false : ((kotlin.reflect.jvm.internal.impl.types.checker.q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).isSubtypeOf(l1, h00.getType()))) {
                    m00 = m01;
                }
            }
        }
        while(m00 == null);
        return m00;
    }

    public final m0 v(kotlin.reflect.jvm.internal.impl.descriptors.h0 h00, l l0) {
        kotlin.reflect.jvm.internal.impl.descriptors.i0 i00 = h00.getGetter();
        String s = null;
        kotlin.reflect.jvm.internal.impl.descriptors.i0 i01 = i00 == null ? null : ((kotlin.reflect.jvm.internal.impl.descriptors.i0)SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(i00));
        if(i01 != null) {
            s = ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(i01);
        }
        if(s != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(this.m, i01)) {
            return LazyJavaClassMemberScope.u(h00, s, l0);
        }
        String s1 = h00.getName().asString();
        A.checkNotNullExpressionValue(s1, "name.asString()");
        return LazyJavaClassMemberScope.u(h00, kotlin.reflect.jvm.internal.impl.load.java.E.getterName(s1), l0);
    }

    public static m0 w(kotlin.reflect.jvm.internal.impl.descriptors.h0 h00, l l0) {
        m0 m00;
        String s = h00.getName().asString();
        A.checkNotNullExpressionValue(s, "name.asString()");
        i i0 = i.identifier(kotlin.reflect.jvm.internal.impl.load.java.E.setterName(s));
        A.checkNotNullExpressionValue(i0, "identifier(JvmAbi.setterName(name.asString()))");
        Iterator iterator0 = ((Iterable)l0.invoke(i0)).iterator();
        do {
            m00 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            m0 m01 = (m0)object0;
            kotlin.reflect.jvm.internal.impl.descriptors.impl.F f0 = (kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m01;
            if(f0.getValueParameters().size() == 1) {
                kotlin.reflect.jvm.internal.impl.types.L l1 = f0.getReturnType();
                if(l1 != null && kotlin.reflect.jvm.internal.impl.builtins.n.isUnit(l1)) {
                    List list0 = f0.getValueParameters();
                    A.checkNotNullExpressionValue(list0, "descriptor.valueParameters");
                    kotlin.reflect.jvm.internal.impl.types.L l2 = ((j0)(((z0)s0.single(list0)))).getType();
                    kotlin.reflect.jvm.internal.impl.types.L l3 = h00.getType();
                    if(((kotlin.reflect.jvm.internal.impl.types.checker.q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).equalTypes(l2, l3)) {
                        m00 = m01;
                    }
                }
            }
        }
        while(m00 == null);
        return m00;
    }

    public final LinkedHashSet x(i i0) {
        Iterable iterable0 = this.p();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            n0.addAll(linkedHashSet0, ((kotlin.reflect.jvm.internal.impl.types.L)object0).getMemberScope().getContributedFunctions(i0, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet0;
    }

    public final Set y(i i0) {
        Iterable iterable0 = this.p();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            Iterable iterable1 = ((kotlin.reflect.jvm.internal.impl.types.L)object0).getMemberScope().getContributedVariables(i0, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                arrayList1.add(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object1));
            }
            n0.addAll(arrayList0, arrayList1);
        }
        return s0.toSet(arrayList0);
    }

    public static boolean z(m0 m00, L l0) {
        String s = Z.computeJvmDescriptor$default(m00, false, false, 2, null);
        L l1 = l0.getOriginal();
        A.checkNotNullExpressionValue(l1, "builtinWithErasedParameters.original");
        return A.areEqual(s, Z.computeJvmDescriptor$default(l1, false, false, 2, null)) && !LazyJavaClassMemberScope.t(m00, l0);
    }
}

