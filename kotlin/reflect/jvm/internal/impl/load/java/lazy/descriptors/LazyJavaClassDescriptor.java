package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import i8.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.o;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.load.java.O;
import kotlin.reflect.jvm.internal.impl.load.java.components.h;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b;
import kotlin.reflect.jvm.internal.impl.load.kotlin.u;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.checker.q;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class LazyJavaClassDescriptor extends o implements c {
    public static final d Companion;
    public final g i;
    public final ReflectJavaClass j;
    public final f k;
    public final g l;
    public final l m;
    public final ClassKind n;
    public final Modality o;
    public final N0 p;
    public final boolean q;
    public final LazyJavaClassDescriptor.LazyJavaClassTypeConstructor r;
    public final LazyJavaClassMemberScope s;
    public final ScopesHolderForClass t;
    public final k u;
    public final p v;
    public final i w;
    public final y x;

    static {
        LazyJavaClassDescriptor.Companion = new d(null);
        T0.setOf(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    public LazyJavaClassDescriptor(g g0, m m0, i8.g g1, f f0) {
        A.checkNotNullParameter(g0, "outerContext");
        Modality modality0;
        ClassKind classKind0;
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(g1, "jClass");
        E e0 = g0.getStorageManager();
        ReflectJavaClass reflectJavaClass0 = (ReflectJavaClass)g1;
        super(e0, m0, reflectJavaClass0.getName(), ((e8.o)g0.getComponents().getSourceElementFactory()).source(reflectJavaClass0), false);
        this.i = g0;
        this.j = reflectJavaClass0;
        this.k = f0;
        g g2 = ContextKt.childForClassOrPackage$default(g0, this, reflectJavaClass0, 0, 4, null);
        this.l = g2;
        ((kotlin.reflect.jvm.internal.impl.load.java.components.g)g2.getComponents().getJavaResolverCache()).recordClass(reflectJavaClass0, this);
        this.m = n.lazy(new a() {
            {
                LazyJavaClassDescriptor.this = lazyJavaClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                kotlin.reflect.jvm.internal.impl.name.c c0 = DescriptorUtilsKt.getClassId(LazyJavaClassDescriptor.this);
                return c0 == null ? null : ((u)LazyJavaClassDescriptor.this.getOuterContext().getComponents().getJavaModuleResolver()).getAnnotationsForModuleOwnerOfClass(c0);
            }
        });
        if(reflectJavaClass0.isAnnotationType()) {
            classKind0 = ClassKind.ANNOTATION_CLASS;
        }
        else if(reflectJavaClass0.isInterface()) {
            classKind0 = ClassKind.INTERFACE;
        }
        else {
            classKind0 = reflectJavaClass0.isEnum() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        }
        this.n = classKind0;
        if(reflectJavaClass0.isAnnotationType() || reflectJavaClass0.isEnum()) {
            modality0 = Modality.FINAL;
        }
        else {
            boolean z = reflectJavaClass0.isSealed();
            boolean z1 = reflectJavaClass0.isSealed() || reflectJavaClass0.isAbstract() || reflectJavaClass0.isInterface();
            modality0 = Modality.Companion.convertFromFlags(z, z1, !reflectJavaClass0.isFinal());
        }
        this.o = modality0;
        this.p = reflectJavaClass0.getVisibility();
        this.q = reflectJavaClass0.getOuterClass() != null && !reflectJavaClass0.isStatic();
        this.r = new LazyJavaClassDescriptor.LazyJavaClassTypeConstructor(this);
        LazyJavaClassMemberScope lazyJavaClassMemberScope0 = new LazyJavaClassMemberScope(g2, this, reflectJavaClass0, f0 != null, null, 16, null);
        this.s = lazyJavaClassMemberScope0;
        E e1 = g2.getStorageManager();
        kotlin.reflect.jvm.internal.impl.types.checker.k k0 = ((q)g2.getComponents().getKotlinTypeChecker()).getKotlinTypeRefiner();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor.scopeHolder.1 lazyJavaClassDescriptor$scopeHolder$10 = new U7.l() {
            {
                LazyJavaClassDescriptor.this = lazyJavaClassDescriptor0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.types.checker.k)object0));
            }

            public final LazyJavaClassMemberScope invoke(kotlin.reflect.jvm.internal.impl.types.checker.k k0) {
                A.checkNotNullParameter(k0, "it");
                g g0 = LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this);
                i8.g g1 = LazyJavaClassDescriptor.this.getJClass();
                return LazyJavaClassDescriptor.access$getAdditionalSupertypeClassDescriptor$p(LazyJavaClassDescriptor.this) == null ? new LazyJavaClassMemberScope(g0, LazyJavaClassDescriptor.this, g1, false, LazyJavaClassDescriptor.access$getUnsubstitutedMemberScope$p(LazyJavaClassDescriptor.this)) : new LazyJavaClassMemberScope(g0, LazyJavaClassDescriptor.this, g1, true, LazyJavaClassDescriptor.access$getUnsubstitutedMemberScope$p(LazyJavaClassDescriptor.this));
            }
        };
        this.t = ScopesHolderForClass.Companion.create(this, e1, k0, lazyJavaClassDescriptor$scopeHolder$10);
        this.u = new k(lazyJavaClassMemberScope0);
        this.v = new p(g2, reflectJavaClass0, this);
        this.w = e.resolveAnnotations(g2, reflectJavaClass0);
        this.x = ((v)g2.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaClassDescriptor.this = lazyJavaClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Iterable iterable0 = ((ReflectJavaClass)LazyJavaClassDescriptor.this.getJClass()).getTypeParameters();
                LazyJavaClassDescriptor lazyJavaClassDescriptor0 = LazyJavaClassDescriptor.this;
                List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    i8.y y0 = (i8.y)object0;
                    v0 v00 = LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getTypeParameterResolver().resolveTypeParameter(y0);
                    if(v00 == null) {
                        throw new AssertionError("Parameter " + y0 + " surely belongs to class " + lazyJavaClassDescriptor0.getJClass() + ", so it must be resolved");
                    }
                    list0.add(v00);
                }
                return list0;
            }
        });
    }

    public LazyJavaClassDescriptor(g g0, m m0, i8.g g1, f f0, int v, s s0) {
        if((v & 8) != 0) {
            f0 = null;
        }
        this(g0, m0, g1, f0);
    }

    public static final f access$getAdditionalSupertypeClassDescriptor$p(LazyJavaClassDescriptor lazyJavaClassDescriptor0) {
        return lazyJavaClassDescriptor0.k;
    }

    public static final g access$getC$p(LazyJavaClassDescriptor lazyJavaClassDescriptor0) {
        return lazyJavaClassDescriptor0.l;
    }

    public static final LazyJavaClassMemberScope access$getUnsubstitutedMemberScope$p(LazyJavaClassDescriptor lazyJavaClassDescriptor0) {
        return lazyJavaClassDescriptor0.s;
    }

    public final LazyJavaClassDescriptor copy$descriptors_jvm(h h0, f f0) {
        A.checkNotNullParameter(h0, "javaResolverCache");
        kotlin.reflect.jvm.internal.impl.load.java.lazy.a a0 = this.l.getComponents().replace(h0);
        g g0 = ContextKt.replaceComponents(this.l, a0);
        m m0 = this.getContainingDeclaration();
        A.checkNotNullExpressionValue(m0, "containingDeclaration");
        return new LazyJavaClassDescriptor(g0, m0, this.j, f0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public i getAnnotations() {
        return this.w;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public f getCompanionObjectDescriptor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public Collection getConstructors() {
        return this.getConstructors();
    }

    public List getConstructors() {
        return (List)this.s.getConstructors$descriptors_jvm().invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public List getDeclaredTypeParameters() {
        return (List)this.x.invoke();
    }

    public final i8.g getJClass() {
        return this.j;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public ClassKind getKind() {
        return this.n;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public Modality getModality() {
        return this.o;
    }

    public final List getModuleAnnotations() {
        return (List)this.m.getValue();
    }

    public final g getOuterContext() {
        return this.i;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public Collection getSealedSubclasses() {
        if(this.o == Modality.SEALED) {
            kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a0 = b.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null);
            Iterable iterable0 = this.j.getPermittedTypes();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: iterable0) {
                kotlin.reflect.jvm.internal.impl.descriptors.h h0 = this.l.getTypeResolver().transformJavaType(((j)object0), a0).getConstructor().getDeclarationDescriptor();
                f f0 = h0 instanceof f ? ((f)h0) : null;
                if(f0 != null) {
                    arrayList0.add(f0);
                }
            }
            return s0.sortedWith(arrayList0, new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.e());
        }
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o getStaticScope() {
        return this.v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public x0 getTypeConstructor() {
        return this.r;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o getUnsubstitutedInnerClassesScope() {
        return this.u;
    }

    public LazyJavaClassMemberScope getUnsubstitutedMemberScope() {
        kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0 = super.getUnsubstitutedMemberScope();
        A.checkNotNull(o0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope)o0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o getUnsubstitutedMemberScope() {
        return this.getUnsubstitutedMemberScope();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.L
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o getUnsubstitutedMemberScope(kotlin.reflect.jvm.internal.impl.types.checker.k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope)this.t.getScope(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public kotlin.reflect.jvm.internal.impl.descriptors.e getUnsubstitutedPrimaryConstructor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public w0 getValueClassRepresentation() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public G getVisibility() {
        N0 n00 = this.p;
        if(A.areEqual(n00, F.PRIVATE) && this.j.getOuterClass() == null) {
            A.checkNotNullExpressionValue(kotlin.reflect.jvm.internal.impl.load.java.u.PACKAGE_VISIBILITY, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
            return kotlin.reflect.jvm.internal.impl.load.java.u.PACKAGE_VISIBILITY;
        }
        return O.toDescriptorVisibility(n00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isActual() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isCompanionObject() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isData() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isExpect() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isFun() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isInline() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isInner() {
        return this.q;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o, kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
    public boolean isValue() {
        return false;
    }

    @Override
    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.getFqNameUnsafe(this);
    }
}

