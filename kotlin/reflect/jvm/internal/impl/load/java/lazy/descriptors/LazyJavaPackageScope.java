package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import U7.l;
import e8.d;
import e8.h;
import i8.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.java.m;
import kotlin.reflect.jvm.internal.impl.load.java.o;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.K;
import kotlin.reflect.jvm.internal.impl.load.kotlin.M;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.storage.z;

public final class LazyJavaPackageScope extends q {
    public final u m;
    public final LazyJavaPackageFragment n;
    public final z o;
    public final x p;

    public LazyJavaPackageScope(g g0, u u0, LazyJavaPackageFragment lazyJavaPackageFragment0) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(u0, "jPackage");
        A.checkNotNullParameter(lazyJavaPackageFragment0, "ownerDescriptor");
        super(g0);
        this.m = u0;
        this.n = lazyJavaPackageFragment0;
        this.o = ((v)g0.getStorageManager()).createNullableLazyValue(new a(this) {
            final g $c;

            {
                this.$c = g0;
                LazyJavaPackageScope.this = lazyJavaPackageScope0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Set invoke() {
                return ((d)this.$c.getComponents().getFinder()).knownClassNamesInPackage(LazyJavaPackageScope.this.n.getFqName());
            }
        });
        this.p = ((v)g0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l(g0) {
            final g $c;

            {
                LazyJavaPackageScope.this = lazyJavaPackageScope0;
                this.$c = g0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.g)object0));
            }

            public final f invoke(kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.g g0) {
                A.checkNotNullParameter(g0, "request");
                c c0 = new c(LazyJavaPackageScope.this.n.getFqName(), g0.getName());
                K k0 = g0.getJavaClass() == null ? ((h)this.$c.getComponents().getKotlinClassFinder()).findKotlinClassOrContent(c0, LazyJavaPackageScope.access$getJvmMetadataVersion(LazyJavaPackageScope.this)) : ((h)this.$c.getComponents().getKotlinClassFinder()).findKotlinClassOrContent(g0.getJavaClass(), LazyJavaPackageScope.access$getJvmMetadataVersion(LazyJavaPackageScope.this));
                T t0 = k0 == null ? null : k0.toKotlinJvmBinaryClass();
                c c1 = t0 == null ? null : ((e8.g)t0).getClassId();
                if(c1 != null && (c1.isNestedClass() || c1.isLocal())) {
                    return null;
                }
                k k1 = LazyJavaPackageScope.access$resolveKotlinBinaryClass(LazyJavaPackageScope.this, t0);
                if(k1 instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h) {
                    return ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h)k1).getDescriptor();
                }
                if(!(k1 instanceof j)) {
                    if(!(k1 instanceof i)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i8.g g1 = g0.getJavaClass() == null ? ((d)this.$c.getComponents().getFinder()).findClass(new m(c0, null, null, 4, null)) : g0.getJavaClass();
                    if((g1 == null ? null : ((ReflectJavaClass)g1).getLightClassOriginKind()) == LightClassOriginKind.BINARY) {
                        throw new IllegalStateException("Couldn\'t find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + g1 + "\nClassId: " + c0 + "\nfindKotlinClass(JavaClass) = " + M.findKotlinClass(this.$c.getComponents().getKotlinClassFinder(), g1, LazyJavaPackageScope.access$getJvmMetadataVersion(LazyJavaPackageScope.this)) + "\nfindKotlinClass(ClassId) = " + M.findKotlinClass(this.$c.getComponents().getKotlinClassFinder(), c0, LazyJavaPackageScope.access$getJvmMetadataVersion(LazyJavaPackageScope.this)) + '\n');
                    }
                    kotlin.reflect.jvm.internal.impl.name.d d0 = g1 == null ? null : ((ReflectJavaClass)g1).getFqName();
                    if(d0 != null && !d0.isRoot() && A.areEqual(d0.parent(), LazyJavaPackageScope.this.n.getFqName())) {
                        f f0 = new LazyJavaClassDescriptor(this.$c, LazyJavaPackageScope.this.n, g1, null, 8, null);
                        ((o)this.$c.getComponents().getJavaClassesTracker()).reportClass(((kotlin.reflect.jvm.internal.impl.load.java.descriptors.c)f0));
                        return f0;
                    }
                }
                return null;
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set a(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        if(!i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getNON_SINGLETON_CLASSIFIERS_MASK())) {
            return T0.emptySet();
        }
        Set set0 = (Set)this.o.invoke();
        if(set0 != null) {
            Set set1 = new HashSet();
            for(Object object0: set0) {
                set1.add(kotlin.reflect.jvm.internal.impl.name.i.identifier(((String)object0)));
            }
            return set1;
        }
        if(l0 == null) {
            l0 = kotlin.reflect.jvm.internal.impl.utils.l.alwaysTrue();
        }
        Iterable iterable0 = ((y)this.m).getClasses(l0);
        Set set2 = new LinkedHashSet();
        for(Object object1: iterable0) {
            kotlin.reflect.jvm.internal.impl.name.i i1 = null == LightClassOriginKind.SOURCE ? null : ((ReflectJavaClass)(((i8.g)object1))).getName();
            if(i1 != null) {
                set2.add(i1);
            }
        }
        return set2;
    }

    public static final o8.h access$getJvmMetadataVersion(LazyJavaPackageScope lazyJavaPackageScope0) {
        return kotlin.reflect.jvm.internal.impl.utils.j.jvmMetadataVersionOrDefault(lazyJavaPackageScope0.a.getComponents().getDeserializedDescriptorResolver().getComponents().getConfiguration());
    }

    public static final k access$resolveKotlinBinaryClass(LazyJavaPackageScope lazyJavaPackageScope0, T t0) {
        lazyJavaPackageScope0.getClass();
        if(t0 == null) {
            return i.INSTANCE;
        }
        if(((e8.g)t0).getClassHeader().getKind() == KotlinClassHeader.Kind.CLASS) {
            f f0 = lazyJavaPackageScope0.a.getComponents().getDeserializedDescriptorResolver().resolveClass(t0);
            return f0 != null ? new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h(f0) : i.INSTANCE;
        }
        return j.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set computeFunctionNames(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final b computeMemberIndex() {
        return kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.a.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final void d(LinkedHashSet linkedHashSet0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(linkedHashSet0, "result");
        A.checkNotNullParameter(i0, "name");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public final Set f(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0) {
        A.checkNotNullParameter(i0, "kindFilter");
        return T0.emptySet();
    }

    public final f findClassifierByJavaClass$descriptors_jvm(i8.g g0) {
        A.checkNotNullParameter(g0, "javaClass");
        return this.l(((ReflectJavaClass)g0).getName(), ((ReflectJavaClass)g0));
    }

    public f getContributedClassifier(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return this.l(i0, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public kotlin.reflect.jvm.internal.impl.descriptors.h getContributedClassifier(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        return this.getContributedClassifier(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        int v = kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getCLASSIFIERS_MASK();
        if(!i0.acceptsKinds(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getNON_SINGLETON_CLASSIFIERS_MASK() | v)) {
            return h0.emptyList();
        }
        Iterable iterable0 = (Iterable)this.c.invoke();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            kotlin.reflect.jvm.internal.impl.descriptors.m m0 = (kotlin.reflect.jvm.internal.impl.descriptors.m)object0;
            if(m0 instanceof f) {
                kotlin.reflect.jvm.internal.impl.name.i i1 = ((f)m0).getName();
                A.checkNotNullExpressionValue(i1, "it.name");
                if(((Boolean)l0.invoke(i1)).booleanValue()) {
                    arrayList0.add(object0);
                }
            }
        }
        return arrayList0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public kotlin.reflect.jvm.internal.impl.descriptors.m getOwnerDescriptor() {
        return this.n;
    }

    public final f l(kotlin.reflect.jvm.internal.impl.name.i i0, i8.g g0) {
        if(!kotlin.reflect.jvm.internal.impl.name.k.INSTANCE.isSafeIdentifier(i0)) {
            return null;
        }
        Set set0 = (Set)this.o.invoke();
        if(g0 == null && set0 != null && !set0.contains(i0.asString())) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.g g1 = new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.g(i0, g0);
        return (f)this.p.invoke(g1);
    }
}

