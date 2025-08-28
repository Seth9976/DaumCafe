package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import U7.l;
import i8.B;
import i8.n;
import i8.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.E;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.O;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.p;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.z;

public abstract class LazyJavaScope extends p {
    public final g a;
    public final LazyJavaScope b;
    public final y c;
    public final y d;
    public final w e;
    public final x f;
    public final w g;
    public final y h;
    public final y i;
    public final y j;
    public final w k;
    public static final z[] l;

    static {
        LazyJavaScope.l = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    }

    public LazyJavaScope(g g0, LazyJavaScope lazyJavaScope0) {
        A.checkNotNullParameter(g0, "c");
        super();
        this.a = g0;
        this.b = lazyJavaScope0;
        this.c = ((v)g0.getStorageManager()).createRecursionTolerantLazyValue(new a() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                LazyJavaScope lazyJavaScope0 = LazyJavaScope.this;
                i i0 = i.ALL;
                l l0 = o.Companion.getALL_NAME_FILTER();
                lazyJavaScope0.getClass();
                A.checkNotNullParameter(i0, "kindFilter");
                A.checkNotNullParameter(l0, "nameFilter");
                NoLookupLocation noLookupLocation0 = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                if(i0.acceptsKinds(i.Companion.getCLASSIFIERS_MASK())) {
                    for(Object object0: lazyJavaScope0.a(i0, l0)) {
                        kotlin.reflect.jvm.internal.impl.name.i i1 = (kotlin.reflect.jvm.internal.impl.name.i)object0;
                        if(((Boolean)l0.invoke(i1)).booleanValue()) {
                            kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(linkedHashSet0, lazyJavaScope0.getContributedClassifier(i1, noLookupLocation0));
                        }
                    }
                }
                if(i0.acceptsKinds(i.Companion.getFUNCTIONS_MASK()) && !i0.getExcludes().contains(d.INSTANCE)) {
                    for(Object object1: lazyJavaScope0.computeFunctionNames(i0, l0)) {
                        kotlin.reflect.jvm.internal.impl.name.i i2 = (kotlin.reflect.jvm.internal.impl.name.i)object1;
                        if(((Boolean)l0.invoke(i2)).booleanValue()) {
                            linkedHashSet0.addAll(lazyJavaScope0.getContributedFunctions(i2, noLookupLocation0));
                        }
                    }
                }
                if(i0.acceptsKinds(i.Companion.getVARIABLES_MASK()) && !i0.getExcludes().contains(d.INSTANCE)) {
                    for(Object object2: lazyJavaScope0.f(i0)) {
                        kotlin.reflect.jvm.internal.impl.name.i i3 = (kotlin.reflect.jvm.internal.impl.name.i)object2;
                        if(((Boolean)l0.invoke(i3)).booleanValue()) {
                            linkedHashSet0.addAll(lazyJavaScope0.getContributedVariables(i3, noLookupLocation0));
                        }
                    }
                }
                return s0.toList(linkedHashSet0);
            }
        }, h0.emptyList());
        this.d = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final b invoke() {
                return LazyJavaScope.this.computeMemberIndex();
            }
        });
        this.e = ((v)g0.getStorageManager()).createMemoizedFunction(new l() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final Collection invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "name");
                LazyJavaScope lazyJavaScope0 = LazyJavaScope.this.b;
                if(lazyJavaScope0 != null) {
                    return (Collection)((t)LazyJavaScope.access$getDeclaredFunctions$p(lazyJavaScope0)).invoke(i0);
                }
                Collection collection0 = new ArrayList();
                for(Object object0: ((b)LazyJavaScope.this.d.invoke()).findMethodsByName(i0)) {
                    r r0 = (r)object0;
                    f f0 = LazyJavaScope.this.j(r0);
                    if(LazyJavaScope.this.h(f0)) {
                        ((kotlin.reflect.jvm.internal.impl.load.java.components.g)LazyJavaScope.this.a.getComponents().getJavaResolverCache()).recordMethod(r0, f0);
                        ((ArrayList)collection0).add(f0);
                    }
                }
                LazyJavaScope.this.b(i0, ((ArrayList)collection0));
                return collection0;
            }
        });
        this.f = ((v)g0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final kotlin.reflect.jvm.internal.impl.descriptors.h0 invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "name");
                LazyJavaScope lazyJavaScope0 = LazyJavaScope.this;
                LazyJavaScope lazyJavaScope1 = lazyJavaScope0.b;
                if(lazyJavaScope1 != null) {
                    return (kotlin.reflect.jvm.internal.impl.descriptors.h0)LazyJavaScope.access$getDeclaredField$p(lazyJavaScope1).invoke(i0);
                }
                n n0 = ((b)lazyJavaScope0.d.invoke()).findFieldByName(i0);
                return n0 == null || ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t)n0).isEnumEntry() ? null : LazyJavaScope.access$resolveProperty(LazyJavaScope.this, n0);
            }
        });
        this.g = ((v)g0.getStorageManager()).createMemoizedFunction(new l() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final Collection invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "name");
                LinkedHashSet linkedHashSet0 = new LinkedHashSet(((Collection)((t)LazyJavaScope.access$getDeclaredFunctions$p(LazyJavaScope.this)).invoke(i0)));
                LazyJavaScope.access$retainMostSpecificMethods(LazyJavaScope.this, linkedHashSet0);
                LazyJavaScope.this.d(linkedHashSet0, i0);
                return s0.toList(LazyJavaScope.this.a.getComponents().getSignatureEnhancement().enhanceSignatures(LazyJavaScope.this.a, linkedHashSet0));
            }
        });
        this.h = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return LazyJavaScope.this.computeFunctionNames(i.FUNCTIONS, null);
            }
        });
        this.i = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return LazyJavaScope.this.f(i.VARIABLES);
            }
        });
        this.j = ((v)g0.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return LazyJavaScope.this.a(i.CLASSIFIERS, null);
            }
        });
        this.k = ((v)g0.getStorageManager()).createMemoizedFunction(new l() {
            {
                LazyJavaScope.this = lazyJavaScope0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.name.i)object0));
            }

            public final List invoke(kotlin.reflect.jvm.internal.impl.name.i i0) {
                A.checkNotNullParameter(i0, "name");
                ArrayList arrayList0 = new ArrayList();
                kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList0, LazyJavaScope.access$getDeclaredField$p(LazyJavaScope.this).invoke(i0));
                LazyJavaScope.this.e(i0, arrayList0);
                return kotlin.reflect.jvm.internal.impl.resolve.f.isAnnotationClass(LazyJavaScope.this.getOwnerDescriptor()) ? s0.toList(arrayList0) : s0.toList(LazyJavaScope.this.a.getComponents().getSignatureEnhancement().enhanceSignatures(LazyJavaScope.this.a, arrayList0));
            }
        });
    }

    public LazyJavaScope(g g0, LazyJavaScope lazyJavaScope0, int v, s s0) {
        if((v & 2) != 0) {
            lazyJavaScope0 = null;
        }
        this(g0, lazyJavaScope0);
    }

    public abstract Set a(i arg1, l arg2);

    public static final x access$getDeclaredField$p(LazyJavaScope lazyJavaScope0) {
        return lazyJavaScope0.f;
    }

    public static final w access$getDeclaredFunctions$p(LazyJavaScope lazyJavaScope0) {
        return lazyJavaScope0.e;
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.h0 access$resolveProperty(LazyJavaScope lazyJavaScope0, n n0) {
        lazyJavaScope0.getClass();
        boolean z = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)n0).isFinal();
        boolean z1 = true;
        g g0 = lazyJavaScope0.a;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = e.resolveAnnotations(g0, n0);
        m m0 = lazyJavaScope0.getOwnerDescriptor();
        Modality modality0 = Modality.FINAL;
        kotlin.reflect.jvm.internal.impl.descriptors.G g1 = O.toDescriptorVisibility(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)n0).getVisibility());
        kotlin.reflect.jvm.internal.impl.name.i i1 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)n0).getName();
        h8.a a0 = ((e8.o)g0.getComponents().getSourceElementFactory()).source(n0);
        if(!((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)n0).isFinal() || !((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)n0).isStatic()) {
            z1 = false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h0 h00 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.g.create(m0, i0, modality0, g1, !z, i1, a0, z1);
        A.checkNotNullExpressionValue(h00, "create(\n            owne…d.isFinalStatic\n        )");
        ((X)h00).initialize(null, null, null, null);
        L l0 = g0.getTypeResolver().transformJavaType(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t)n0).getType(), kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null));
        if((kotlin.reflect.jvm.internal.impl.builtins.n.isPrimitiveType(l0) || kotlin.reflect.jvm.internal.impl.builtins.n.isString(l0)) && ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t)n0).isFinal() && ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t)n0).isStatic() && ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t)n0).getHasConstantNotNullInitializer()) {
            l0 = R0.makeNotNullable(l0);
            A.checkNotNullExpressionValue(l0, "makeNotNullable(propertyType)");
        }
        ((X)h00).setType(l0, h0.emptyList(), lazyJavaScope0.g(), null, h0.emptyList());
        if(kotlin.reflect.jvm.internal.impl.resolve.f.shouldRecordInitializerForProperty(h00, ((j0)h00).getType())) {
            ((k0)h00).setCompileTimeInitializerFactory(new LazyJavaScope.resolveProperty.1(lazyJavaScope0, n0, ((X)h00)));
        }
        ((kotlin.reflect.jvm.internal.impl.load.java.components.g)g0.getComponents().getJavaResolverCache()).recordField(n0, h00);
        return h00;
    }

    public static final void access$retainMostSpecificMethods(LazyJavaScope lazyJavaScope0, Set set0) {
        lazyJavaScope0.getClass();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: set0) {
            String s = Z.computeJvmDescriptor$default(((m0)object0), false, false, 2, null);
            Object object1 = linkedHashMap0.get(s);
            if(object1 == null) {
                object1 = new ArrayList();
                linkedHashMap0.put(s, object1);
            }
            ((List)object1).add(object0);
        }
        for(Object object2: linkedHashMap0.values()) {
            List list0 = (List)object2;
            if(list0.size() != 1) {
                Collection collection0 = OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(list0, LazyJavaScope.retainMostSpecificMethods.mostSpecificMethods.1.INSTANCE);
                set0.removeAll(list0);
                set0.addAll(collection0);
            }
        }
    }

    public void b(kotlin.reflect.jvm.internal.impl.name.i i0, ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "result");
        A.checkNotNullParameter(i0, "name");
    }

    public static L c(r r0, g g0) {
        A.checkNotNullParameter(r0, "method");
        A.checkNotNullParameter(g0, "c");
        boolean z = ((ReflectJavaClass)((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getContainingClass()).isAnnotationType();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a0 = kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, z, false, null, 6, null);
        return g0.getTypeResolver().transformJavaType(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w)r0).getReturnType(), a0);
    }

    public abstract Set computeFunctionNames(i arg1, l arg2);

    public abstract b computeMemberIndex();

    public abstract void d(LinkedHashSet arg1, kotlin.reflect.jvm.internal.impl.name.i arg2);

    public abstract void e(kotlin.reflect.jvm.internal.impl.name.i arg1, ArrayList arg2);

    public abstract Set f(i arg1);

    public abstract kotlin.reflect.jvm.internal.impl.descriptors.k0 g();

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getClassifierNames() {
        return (Set)D.getValue(this.j, this, LazyJavaScope.l[2]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return (Collection)this.c.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return !this.getFunctionNames().contains(i0) ? h0.emptyList() : ((Collection)((t)this.g).invoke(i0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return !this.getVariableNames().contains(i0) ? h0.emptyList() : ((Collection)((t)this.k).invoke(i0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getFunctionNames() {
        return (Set)D.getValue(this.h, this, LazyJavaScope.l[0]);
    }

    public abstract m getOwnerDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getVariableNames() {
        return (Set)D.getValue(this.i, this, LazyJavaScope.l[1]);
    }

    public boolean h(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        return true;
    }

    public abstract kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.l i(r arg1, ArrayList arg2, L arg3, List arg4);

    public final f j(r r0) {
        Map map0;
        A.checkNotNullParameter(r0, "method");
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = e.resolveAnnotations(this.a, r0);
        f f0 = f.createJavaMethod(this.getOwnerDescriptor(), i0, ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getName(), ((e8.o)this.a.getComponents().getSourceElementFactory()).source(r0), ((b)this.d.invoke()).findRecordComponentByName(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getName()) != null && ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w)r0).getValueParameters().isEmpty());
        A.checkNotNullExpressionValue(f0, "createJavaMethod(\n      …eters.isEmpty()\n        )");
        g g0 = ContextKt.childForMethod$default(this.a, f0, r0, 0, 4, null);
        Iterable iterable0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w)r0).getTypeParameters();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            v0 v00 = g0.getTypeParameterResolver().resolveTypeParameter(((i8.y)object0));
            A.checkNotNull(v00);
            arrayList0.add(v00);
        }
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m m0 = LazyJavaScope.k(g0, f0, ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w)r0).getValueParameters());
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.l l0 = this.i(r0, arrayList0, LazyJavaScope.c(r0, g0), m0.getDescriptors());
        L l1 = l0.getReceiverType();
        kotlin.reflect.jvm.internal.impl.descriptors.k0 k00 = l1 == null ? null : kotlin.reflect.jvm.internal.impl.resolve.e.createExtensionReceiverParameterForCallable(f0, l1, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY());
        kotlin.reflect.jvm.internal.impl.descriptors.k0 k01 = this.g();
        List list0 = h0.emptyList();
        List list1 = l0.getTypeParameters();
        List list2 = l0.getValueParameters();
        L l2 = l0.getReturnType();
        boolean z = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).isAbstract();
        boolean z1 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).isFinal();
        Modality modality0 = Modality.Companion.convertFromFlags(false, z, !z1);
        kotlin.reflect.jvm.internal.impl.descriptors.G g1 = O.toDescriptorVisibility(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v)r0).getVisibility());
        if(l0.getReceiverType() == null) {
            map0 = G0.emptyMap();
        }
        else {
            Object object1 = s0.first(m0.getDescriptors());
            map0 = F0.mapOf(kotlin.t.to(f.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER, object1));
        }
        f0.initialize(k00, k01, list0, list1, list2, l2, modality0, g1, map0);
        f0.setParameterNamesStatus(l0.getHasStableParameterNames(), m0.getHasSynthesizedNames());
        if(!l0.getErrors().isEmpty()) {
            ((kotlin.reflect.jvm.internal.impl.load.java.components.i)g0.getComponents().getSignaturePropagator()).reportSignatureErrors(f0, l0.getErrors());
        }
        return f0;
    }

    public static kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m k(g g0, F f0, List list0) {
        kotlin.reflect.jvm.internal.impl.name.i i1;
        Pair pair0;
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(f0, "function");
        A.checkNotNullParameter(list0, "jValueParameters");
        Iterable iterable0 = s0.withIndex(list0);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        boolean z = false;
        for(Object object0: iterable0) {
            int v = ((x0)object0).component1();
            B b0 = (B)((x0)object0).component2();
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = e.resolveAnnotations(g0, b0);
            kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a0 = kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null);
            E e0 = (E)b0;
            i8.f f1 = null;
            if(e0.isVararg()) {
                i8.x x0 = e0.getType();
                if(x0 instanceof i8.f) {
                    f1 = (i8.f)x0;
                }
                if(f1 == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + e0);
                }
                L l0 = g0.getTypeResolver().transformArrayType(f1, a0, true);
                pair0 = kotlin.t.to(l0, g0.getModule().getBuiltIns().getArrayElementType(l0));
            }
            else {
                pair0 = kotlin.t.to(g0.getTypeResolver().transformJavaType(e0.getType(), a0), null);
            }
            L l1 = (L)pair0.component1();
            Object object1 = pair0.component2();
            if(!A.areEqual(f0.getName().asString(), "equals") || list0.size() != 1 || !A.areEqual(g0.getModule().getBuiltIns().getNullableAnyType(), l1)) {
                i1 = e0.getName();
                if(i1 == null) {
                    z = true;
                }
                if(i1 == null) {
                    i1 = kotlin.reflect.jvm.internal.impl.name.i.identifier(("p" + v));
                    A.checkNotNullExpressionValue(i1, "identifier(\"p$index\")");
                }
            }
            else {
                i1 = kotlin.reflect.jvm.internal.impl.name.i.identifier("other");
            }
            A.checkNotNullExpressionValue(i1, "if (function.name.asStri…(\"p$index\")\n            }");
            arrayList0.add(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i0(f0, null, v, i0, i1, l1, false, false, false, ((L)object1), ((e8.o)g0.getComponents().getSourceElementFactory()).source(e0)));
        }
        return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m(s0.toList(arrayList0), z);
    }

    @Override
    public String toString() {
        return "Lazy scope for " + this.getOwnerDescriptor();
    }
}

