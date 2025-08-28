package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import U7.l;
import c8.b;
import c8.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.p;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.s;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Y;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.a;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.utils.t;
import kotlin.reflect.z;

public final class JvmBuiltInsCustomizer implements b, f {
    public final U a;
    public final g b;
    public final y c;
    public final T d;
    public final y e;
    public final a f;
    public final y g;
    public static final z[] h;

    static {
        JvmBuiltInsCustomizer.h = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JvmBuiltInsCustomizer.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JvmBuiltInsCustomizer.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JvmBuiltInsCustomizer.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
    }

    public JvmBuiltInsCustomizer(U u0, E e0, U7.a a0) {
        A.checkNotNullParameter(u0, "moduleDescriptor");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(a0, "settingsComputation");
        super();
        this.a = u0;
        this.b = g.INSTANCE;
        this.c = ((v)e0).createLazyValue(a0);
        n n0 = new n(u0, new d("java.io"));  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/impl/Q;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/U;Lkotlin/reflect/jvm/internal/impl/name/d;)V
        List list0 = f0.listOf(new LazyWrappedType(((v)e0), new JvmBuiltInsCustomizer.createMockJavaIoSerializableType.superTypes.1(this)));
        p p0 = new p(n0, i.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, list0, o0.NO_SOURCE, false, ((v)e0));
        p0.initialize(kotlin.reflect.jvm.internal.impl.resolve.scopes.n.INSTANCE, T0.emptySet(), null);
        T t0 = p0.getDefaultType();
        A.checkNotNullExpressionValue(t0, "mockSerializableClass.defaultType");
        this.d = t0;
        this.e = ((v)e0).createLazyValue(new U7.a(((v)e0)) {
            final E $storageManager;

            {
                JvmBuiltInsCustomizer.this = jvmBuiltInsCustomizer0;
                this.$storageManager = e0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final T invoke() {
                U u0 = JvmBuiltInsCustomizer.access$getSettings(JvmBuiltInsCustomizer.this).getOwnerModuleDescriptor();
                c c0 = JvmBuiltInClassDescriptorFactory.Companion.getCLONEABLE_CLASS_ID();
                U u1 = JvmBuiltInsCustomizer.access$getSettings(JvmBuiltInsCustomizer.this).getOwnerModuleDescriptor();
                return FindClassInModuleKt.findNonGenericClassAcrossDependencies(u0, c0, new NotFoundClasses(this.$storageManager, u1)).getDefaultType();
            }
        });
        this.f = ((v)e0).createCacheWithNotNullValues();
        this.g = ((v)e0).createLazyValue(new U7.a() {
            {
                JvmBuiltInsCustomizer.this = jvmBuiltInsCustomizer0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.i invoke() {
                List list0 = f0.listOf(AnnotationUtilKt.createDeprecatedAnnotation$default(JvmBuiltInsCustomizer.access$getModuleDescriptor$p(JvmBuiltInsCustomizer.this).getBuiltIns(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, 6, null));
                return kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.create(list0);
            }
        });
    }

    public final LazyJavaClassDescriptor a(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        if(kotlin.reflect.jvm.internal.impl.builtins.n.isAny(f0)) {
            return null;
        }
        if(!kotlin.reflect.jvm.internal.impl.builtins.n.isUnderKotlinPackage(f0)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.f f1 = DescriptorUtilsKt.getFqNameUnsafe(f0);
        if(!f1.isSafe()) {
            return null;
        }
        c c0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.mapKotlinToJava(f1);
        if(c0 != null) {
            d d0 = c0.asSingleFqName();
            if(d0 != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.f f2 = s.resolveClassByFqName(this.b().getOwnerModuleDescriptor(), d0, NoLookupLocation.FROM_BUILTINS);
                return f2 instanceof LazyJavaClassDescriptor ? ((LazyJavaClassDescriptor)f2) : null;
            }
        }
        return null;
    }

    public static final g access$getJ2kClassMapper$p(JvmBuiltInsCustomizer jvmBuiltInsCustomizer0) {
        return jvmBuiltInsCustomizer0.b;
    }

    public static final U access$getModuleDescriptor$p(JvmBuiltInsCustomizer jvmBuiltInsCustomizer0) {
        return jvmBuiltInsCustomizer0.a;
    }

    public static final kotlin.reflect.jvm.internal.impl.builtins.jvm.i access$getSettings(JvmBuiltInsCustomizer jvmBuiltInsCustomizer0) {
        return jvmBuiltInsCustomizer0.b();
    }

    public final kotlin.reflect.jvm.internal.impl.builtins.jvm.i b() {
        return (kotlin.reflect.jvm.internal.impl.builtins.jvm.i)D.getValue(this.c, this, JvmBuiltInsCustomizer.h[0]);
    }

    @Override  // c8.b
    public Collection getConstructors(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        if(f0.getKind() == ClassKind.CLASS && this.b().isAdditionalBuiltInsFeatureSupported()) {
            LazyJavaClassDescriptor lazyJavaClassDescriptor0 = this.a(f0);
            if(lazyJavaClassDescriptor0 == null) {
                return h0.emptyList();
            }
            d d0 = DescriptorUtilsKt.getFqNameSafe(lazyJavaClassDescriptor0);
            kotlin.reflect.jvm.internal.impl.builtins.n n0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.Companion.getInstance();
            kotlin.reflect.jvm.internal.impl.descriptors.f f1 = g.mapJavaToKotlin$default(this.b, d0, n0, null, 4, null);
            if(f1 == null) {
                return h0.emptyList();
            }
            O0 o00 = kotlin.reflect.jvm.internal.impl.builtins.jvm.s.createMappedTypeParametersSubstitution(f1, lazyJavaClassDescriptor0).buildSubstitutor();
            Iterable iterable0 = lazyJavaClassDescriptor0.getConstructors();
            ArrayList arrayList0 = new ArrayList();
            Iterator iterator0 = iterable0.iterator();
        label_14:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                e e0 = (e)object0;
                F f2 = (F)e0;
                if(f2.getVisibility().isPublicAPI()) {
                    Collection collection0 = f1.getConstructors();
                    A.checkNotNullExpressionValue(collection0, "defaultKotlinVersion.constructors");
                    Iterable iterable1 = collection0;
                    if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                        for(Object object1: iterable1) {
                            A.checkNotNullExpressionValue(((e)object1), "it");
                            if(u.getBothWaysOverridability(((e)object1), ((kotlin.reflect.jvm.internal.impl.descriptors.impl.n)e0).substitute(o00)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                                continue label_14;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    if(f2.getValueParameters().size() == 1) {
                        List list0 = f2.getValueParameters();
                        A.checkNotNullExpressionValue(list0, "valueParameters");
                        h h0 = ((j0)(((z0)s0.single(list0)))).getType().getConstructor().getDeclarationDescriptor();
                        if(!A.areEqual((h0 == null ? null : DescriptorUtilsKt.getFqNameUnsafe(h0)), DescriptorUtilsKt.getFqNameUnsafe(f0))) {
                            goto label_34;
                        }
                    }
                    else {
                    label_34:
                        if(!kotlin.reflect.jvm.internal.impl.builtins.n.isDeprecated(e0)) {
                            String s = Z.computeJvmDescriptor$default(e0, false, false, 3, null);
                            if(!r.INSTANCE.getHIDDEN_CONSTRUCTOR_SIGNATURES().contains(Y.signature(SignatureBuildingComponents.INSTANCE, lazyJavaClassDescriptor0, s))) {
                                arrayList0.add(object0);
                            }
                        }
                    }
                }
            }
            Collection collection1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
            for(Object object2: arrayList0) {
                K k0 = ((F)(((e)object2))).newCopyBuilder();
                k0.setOwner(f0);
                k0.setReturnType(f0.getDefaultType());
                k0.setPreserveSourceElement();
                k0.setSubstitution(o00.getSubstitution());
                String s1 = Z.computeJvmDescriptor$default(((e)object2), false, false, 3, null);
                if(!r.INSTANCE.getVISIBLE_CONSTRUCTOR_SIGNATURES().contains(Y.signature(SignatureBuildingComponents.INSTANCE, lazyJavaClassDescriptor0, s1))) {
                    k0.setAdditionalAnnotations(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.i)D.getValue(this.g, this, JvmBuiltInsCustomizer.h[2])));
                }
                L l0 = k0.build();
                A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                ((ArrayList)collection1).add(((e)l0));
            }
            return collection1;
        }
        return h0.emptyList();
    }

    @Override  // c8.b
    public Collection getFunctions(i i0, kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        m0 m01;
        boolean z3;
        Collection collection0;
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(f0, "classDescriptor");
        boolean z = A.areEqual(i0, kotlin.reflect.jvm.internal.impl.builtins.jvm.b.Companion.getCLONE_NAME());
        z[] arr_z = JvmBuiltInsCustomizer.h;
        if(z && f0 instanceof DeserializedClassDescriptor && kotlin.reflect.jvm.internal.impl.builtins.n.isArrayOrPrimitiveArray(f0)) {
            List list0 = ((DeserializedClassDescriptor)f0).getClassProto().getFunctionList();
            A.checkNotNullExpressionValue(list0, "classDescriptor.classProto.functionList");
            if(!(list0 instanceof Collection) || !list0.isEmpty()) {
                for(Object object0: list0) {
                    if(A.areEqual(B.getName(((DeserializedClassDescriptor)f0).getC().getNameResolver(), ((ProtoBuf.Function)object0).getName()), kotlin.reflect.jvm.internal.impl.builtins.jvm.b.Companion.getCLONE_NAME())) {
                        return h0.emptyList();
                    }
                    if(false) {
                        break;
                    }
                }
            }
            K k0 = ((m0)s0.single(((T)D.getValue(this.e, this, arr_z[1])).getMemberScope().getContributedFunctions(i0, NoLookupLocation.FROM_BUILTINS))).newCopyBuilder();
            k0.setOwner(((DeserializedClassDescriptor)f0));
            k0.setVisibility(kotlin.reflect.jvm.internal.impl.descriptors.F.PUBLIC);
            k0.setReturnType(((DeserializedClassDescriptor)f0).getDefaultType());
            k0.setDispatchReceiverParameter(((DeserializedClassDescriptor)f0).getThisAsReceiverParameter());
            L l0 = k0.build();
            A.checkNotNull(l0);
            return f0.listOf(((m0)l0));
        }
        if(!this.b().isAdditionalBuiltInsFeatureSupported()) {
            return h0.emptyList();
        }
        kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer.getFunctions.2 jvmBuiltInsCustomizer$getFunctions$20 = new l() {
            final i $name;

            {
                this.$name = i0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((o)object0));
            }

            public final Collection invoke(o o0) {
                A.checkNotNullParameter(o0, "it");
                return o0.getContributedFunctions(this.$name, NoLookupLocation.FROM_BUILTINS);
            }
        };
        LazyJavaClassDescriptor lazyJavaClassDescriptor0 = this.a(f0);
        boolean z1 = false;
        if(lazyJavaClassDescriptor0 == null) {
            collection0 = h0.emptyList();
        }
        else {
            d d0 = DescriptorUtilsKt.getFqNameSafe(lazyJavaClassDescriptor0);
            g g0 = this.b;
            Iterable iterable0 = g0.mapPlatformClass(d0, kotlin.reflect.jvm.internal.impl.builtins.jvm.d.Companion.getInstance());
            kotlin.reflect.jvm.internal.impl.descriptors.f f1 = (kotlin.reflect.jvm.internal.impl.descriptors.f)s0.lastOrNull(iterable0);
            if(f1 == null) {
                collection0 = h0.emptyList();
            }
            else {
                kotlin.reflect.jvm.internal.impl.utils.r r0 = t.Companion;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object1: iterable0) {
                    arrayList0.add(DescriptorUtilsKt.getFqNameSafe(((kotlin.reflect.jvm.internal.impl.descriptors.f)object1)));
                }
                t t0 = r0.create(arrayList0);
                boolean z2 = g0.isMutable(f0);
                d d1 = DescriptorUtilsKt.getFqNameSafe(lazyJavaClassDescriptor0);
                JvmBuiltInsCustomizer.getAdditionalFunctions.fakeJavaClassDescriptor.1 jvmBuiltInsCustomizer$getAdditionalFunctions$fakeJavaClassDescriptor$10 = new JvmBuiltInsCustomizer.getAdditionalFunctions.fakeJavaClassDescriptor.1(lazyJavaClassDescriptor0, f1);
                o o0 = ((kotlin.reflect.jvm.internal.impl.descriptors.f)((kotlin.reflect.jvm.internal.impl.storage.i)this.f).computeIfAbsent(d1, jvmBuiltInsCustomizer$getAdditionalFunctions$fakeJavaClassDescriptor$10)).getUnsubstitutedMemberScope();
                A.checkNotNullExpressionValue(o0, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
                Iterable iterable1 = (Iterable)jvmBuiltInsCustomizer$getFunctions$20.invoke(o0);
                ArrayList arrayList1 = new ArrayList();
                for(Object object2: iterable1) {
                    m0 m00 = (m0)object2;
                    F f2 = (F)m00;
                    if(f2.getKind() == CallableMemberDescriptor.Kind.DECLARATION && f2.getVisibility().isPublicAPI() && !kotlin.reflect.jvm.internal.impl.builtins.n.isDeprecated(m00)) {
                        Collection collection1 = f2.getOverriddenDescriptors();
                        A.checkNotNullExpressionValue(collection1, "analogueMember.overriddenDescriptors");
                        Iterable iterable2 = collection1;
                        if(!(iterable2 instanceof Collection) || !((Collection)iterable2).isEmpty()) {
                            for(Object object3: iterable2) {
                                m m0 = ((L)object3).getContainingDeclaration();
                                A.checkNotNullExpressionValue(m0, "it.containingDeclaration");
                                if(!t0.contains(DescriptorUtilsKt.getFqNameSafe(m0))) {
                                    continue;
                                }
                                goto label_82;
                            }
                        }
                        m m1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)m00).getContainingDeclaration();
                        A.checkNotNull(m1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String s = Z.computeJvmDescriptor$default(m00, false, false, 3, null);
                        if((r.INSTANCE.getMUTABLE_METHOD_SIGNATURES().contains(Y.signature(SignatureBuildingComponents.INSTANCE, ((kotlin.reflect.jvm.internal.impl.descriptors.f)m1), s)) ^ z2) == 0) {
                            Collection collection2 = f0.listOf(m00);
                            JvmBuiltInsCustomizer.isMutabilityViolation.2 jvmBuiltInsCustomizer$isMutabilityViolation$20 = new JvmBuiltInsCustomizer.isMutabilityViolation.2(this);
                            Boolean boolean0 = kotlin.reflect.jvm.internal.impl.utils.i.ifAny(collection2, k.INSTANCE, jvmBuiltInsCustomizer$isMutabilityViolation$20);
                            A.checkNotNullExpressionValue(boolean0, "private fun SimpleFuncti…scriptor)\n        }\n    }");
                            z3 = boolean0.booleanValue();
                        }
                        else {
                            z3 = true;
                        }
                        if(!z3) {
                            z1 = true;
                        }
                    }
                label_82:
                    if(z1) {
                        arrayList1.add(object2);
                    }
                    z1 = false;
                }
                collection0 = arrayList1;
            }
        }
        Collection collection3 = new ArrayList();
        for(Object object4: collection0) {
            m m2 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)(((m0)object4))).getContainingDeclaration();
            A.checkNotNull(m2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            L l1 = ((F)(((m0)object4))).substitute(kotlin.reflect.jvm.internal.impl.builtins.jvm.s.createMappedTypeParametersSubstitution(((kotlin.reflect.jvm.internal.impl.descriptors.f)m2), f0).buildSubstitutor());
            A.checkNotNull(l1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            K k1 = ((m0)l1).newCopyBuilder();
            k1.setOwner(f0);
            k1.setDispatchReceiverParameter(f0.getThisAsReceiverParameter());
            k1.setPreserveSourceElement();
            m m3 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)(((m0)object4))).getContainingDeclaration();
            A.checkNotNull(m3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String s1 = Z.computeJvmDescriptor$default(((m0)object4), false, false, 3, null);
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            Object object5 = kotlin.reflect.jvm.internal.impl.utils.i.dfs(f0.listOf(((kotlin.reflect.jvm.internal.impl.descriptors.f)m3)), new kotlin.reflect.jvm.internal.impl.builtins.jvm.l(this), new kotlin.reflect.jvm.internal.impl.builtins.jvm.o(s1, ref$ObjectRef0));
            A.checkNotNullExpressionValue(object5, "jvmDescriptor = computeJ…CONSIDERED\n            })");
            int v = kotlin.reflect.jvm.internal.impl.builtins.jvm.m.$EnumSwitchMapping$0[((JvmBuiltInsCustomizer.JDKMemberStatus)object5).ordinal()];
            if(v != 1) {
                switch(v) {
                    case 2: {
                        k1.setAdditionalAnnotations(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.i)D.getValue(this.g, this, arr_z[2])));
                        goto label_113;
                    }
                    case 3: {
                        break;
                    }
                    default: {
                        goto label_113;
                    }
                }
            }
            else if(!Q.isFinalClass(f0)) {
                k1.setHiddenForResolutionEverywhereBesideSupercalls();
            label_113:
                L l2 = k1.build();
                A.checkNotNull(l2);
                m01 = (m0)l2;
            }
            else {
                m01 = null;
            }
            if(m01 != null) {
                ((ArrayList)collection3).add(m01);
            }
        }
        return collection3;
    }

    @Override  // c8.b
    public Collection getFunctionsNames(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        return this.getFunctionsNames(f0);
    }

    public Set getFunctionsNames(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        if(!this.b().isAdditionalBuiltInsFeatureSupported()) {
            return T0.emptySet();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor0 = this.a(f0);
        if(lazyJavaClassDescriptor0 != null) {
            LazyJavaClassMemberScope lazyJavaClassMemberScope0 = lazyJavaClassDescriptor0.getUnsubstitutedMemberScope();
            if(lazyJavaClassMemberScope0 != null) {
                Set set0 = lazyJavaClassMemberScope0.getFunctionNames();
                return set0 == null ? T0.emptySet() : set0;
            }
        }
        return T0.emptySet();
    }

    @Override  // c8.b
    public Collection getSupertypes(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        kotlin.reflect.jvm.internal.impl.name.f f1 = DescriptorUtilsKt.getFqNameUnsafe(f0);
        r r0 = r.INSTANCE;
        boolean z = r0.isArrayOrPrimitiveArray(f1);
        T t0 = this.d;
        if(z) {
            T t1 = (T)D.getValue(this.e, this, JvmBuiltInsCustomizer.h[1]);
            A.checkNotNullExpressionValue(t1, "cloneableType");
            return h0.listOf(new kotlin.reflect.jvm.internal.impl.types.L[]{t1, t0});
        }
        return r0.isSerializableInJava(f1) ? f0.listOf(t0) : h0.emptyList();
    }

    @Override  // c8.f
    public boolean isFunctionAvailable(kotlin.reflect.jvm.internal.impl.descriptors.f f0, m0 m00) {
        A.checkNotNullParameter(f0, "classDescriptor");
        A.checkNotNullParameter(m00, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptor0 = this.a(f0);
        if(lazyJavaClassDescriptor0 == null) {
            return true;
        }
        if(!((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)m00).getAnnotations().hasAnnotation(c8.g.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME())) {
            return true;
        }
        if(!this.b().isAdditionalBuiltInsFeatureSupported()) {
            return false;
        }
        String s = Z.computeJvmDescriptor$default(m00, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScope0 = lazyJavaClassDescriptor0.getUnsubstitutedMemberScope();
        i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.r)m00).getName();
        A.checkNotNullExpressionValue(i0, "functionDescriptor.name");
        Iterable iterable0 = lazyJavaClassMemberScope0.getContributedFunctions(i0, NoLookupLocation.FROM_BUILTINS);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(A.areEqual(Z.computeJvmDescriptor$default(((m0)object0), false, false, 3, null), s)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }
}

