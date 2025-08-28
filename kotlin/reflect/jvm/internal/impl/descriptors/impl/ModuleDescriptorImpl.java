package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import p8.a;

public final class ModuleDescriptorImpl extends r implements U {
    public final E d;
    public final n e;
    public final Map f;
    public final kotlin.reflect.jvm.internal.impl.descriptors.impl.U g;
    public N h;
    public a0 i;
    public final boolean j;
    public final w k;
    public final l l;

    public ModuleDescriptorImpl(i i0, E e0, n n0, a a0) {
        A.checkNotNullParameter(i0, "moduleName");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(n0, "builtIns");
        this(i0, e0, n0, a0, null, null, 0x30, null);
    }

    public ModuleDescriptorImpl(i i0, E e0, n n0, a a0, Map map0, i i1) {
        A.checkNotNullParameter(i0, "moduleName");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(n0, "builtIns");
        A.checkNotNullParameter(map0, "capabilities");
        super(kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0);
        this.d = e0;
        this.e = n0;
        if(!i0.isSpecial()) {
            throw new IllegalArgumentException("Module name must be special: " + i0);
        }
        this.f = map0;
        kotlin.reflect.jvm.internal.impl.descriptors.impl.U u0 = (kotlin.reflect.jvm.internal.impl.descriptors.impl.U)this.getCapability(kotlin.reflect.jvm.internal.impl.descriptors.impl.U.Companion.getCAPABILITY());
        if(u0 == null) {
            u0 = T.INSTANCE;
        }
        this.g = u0;
        this.j = true;
        this.k = ((v)e0).createMemoizedFunction(new U7.l() {
            {
                ModuleDescriptorImpl.this = moduleDescriptorImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final d0 invoke(d d0) {
                A.checkNotNullParameter(d0, "fqName");
                kotlin.reflect.jvm.internal.impl.descriptors.impl.U u0 = ModuleDescriptorImpl.access$getPackageViewDescriptorFactory$p(ModuleDescriptorImpl.this);
                E e0 = ModuleDescriptorImpl.access$getStorageManager$p(ModuleDescriptorImpl.this);
                return ((T)u0).compute(ModuleDescriptorImpl.this, d0, e0);
            }
        });
        this.l = kotlin.n.lazy(new U7.a() {
            {
                ModuleDescriptorImpl.this = moduleDescriptorImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final q invoke() {
                N n0 = ModuleDescriptorImpl.access$getDependencies$p(ModuleDescriptorImpl.this);
                ModuleDescriptorImpl moduleDescriptorImpl0 = ModuleDescriptorImpl.this;
                if(n0 == null) {
                    throw new AssertionError("Dependencies of module " + ModuleDescriptorImpl.access$getId(moduleDescriptorImpl0) + " were not set before querying module content");
                }
                List list0 = ((O)n0).getAllDependencies();
                ModuleDescriptorImpl.this.assertValid();
                list0.contains(ModuleDescriptorImpl.this);
                for(Object object0: list0) {
                    ModuleDescriptorImpl.access$isInitialized(((ModuleDescriptorImpl)object0));
                }
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object1: list0) {
                    a0 a00 = ModuleDescriptorImpl.access$getPackageFragmentProviderForModuleContent$p(((ModuleDescriptorImpl)object1));
                    A.checkNotNull(a00);
                    arrayList0.add(a00);
                }
                return new q(arrayList0, "CompositeProvider@ModuleDescriptor for " + ModuleDescriptorImpl.this.getName());
            }
        });
    }

    public ModuleDescriptorImpl(i i0, E e0, n n0, a a0, Map map0, i i1, int v, s s0) {
        this(i0, e0, n0, ((v & 8) == 0 ? a0 : null), ((v & 16) == 0 ? map0 : G0.emptyMap()), ((v & 0x20) == 0 ? i1 : null));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r, kotlin.reflect.jvm.internal.impl.descriptors.U
    public Object accept(o o0, Object object0) {
        return kotlin.reflect.jvm.internal.impl.descriptors.T.accept(this, o0, object0);
    }

    public static final N access$getDependencies$p(ModuleDescriptorImpl moduleDescriptorImpl0) {
        return moduleDescriptorImpl0.h;
    }

    public static final String access$getId(ModuleDescriptorImpl moduleDescriptorImpl0) {
        String s = moduleDescriptorImpl0.getName().toString();
        A.checkNotNullExpressionValue(s, "name.toString()");
        return s;
    }

    public static final a0 access$getPackageFragmentProviderForModuleContent$p(ModuleDescriptorImpl moduleDescriptorImpl0) {
        return moduleDescriptorImpl0.i;
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.impl.U access$getPackageViewDescriptorFactory$p(ModuleDescriptorImpl moduleDescriptorImpl0) {
        return moduleDescriptorImpl0.g;
    }

    public static final E access$getStorageManager$p(ModuleDescriptorImpl moduleDescriptorImpl0) {
        return moduleDescriptorImpl0.d;
    }

    public static final boolean access$isInitialized(ModuleDescriptorImpl moduleDescriptorImpl0) {
        return moduleDescriptorImpl0.i != null;
    }

    public void assertValid() {
        if(!this.isValid()) {
            kotlin.reflect.jvm.internal.impl.descriptors.N.moduleInvalidated(this);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public n getBuiltIns() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public Object getCapability(S s0) {
        A.checkNotNullParameter(s0, "capability");
        Object object0 = this.f.get(s0);
        return object0 == null ? null : object0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r, kotlin.reflect.jvm.internal.impl.descriptors.U
    public m getContainingDeclaration() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public List getExpectedByModules() {
        N n0 = this.h;
        if(n0 != null) {
            return ((O)n0).getDirectExpectedByDependencies();
        }
        String s = this.getName().toString();
        A.checkNotNullExpressionValue(s, "name.toString()");
        throw new AssertionError("Dependencies of module " + s + " were not set");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public d0 getPackage(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        this.assertValid();
        return (d0)((t)this.k).invoke(d0);
    }

    public final a0 getPackageFragmentProvider() {
        this.assertValid();
        return (q)this.l.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public Collection getSubPackagesOf(d d0, U7.l l0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(l0, "nameFilter");
        this.assertValid();
        return this.getPackageFragmentProvider().getSubPackagesOf(d0, l0);
    }

    public final void initialize(a0 a00) {
        A.checkNotNullParameter(a00, "providerForModuleContent");
        this.i = a00;
    }

    public boolean isValid() {
        return this.j;
    }

    public final void setDependencies(List list0) {
        A.checkNotNullParameter(list0, "descriptors");
        this.setDependencies(list0, T0.emptySet());
    }

    public final void setDependencies(List list0, Set set0) {
        A.checkNotNullParameter(list0, "descriptors");
        A.checkNotNullParameter(set0, "friends");
        this.setDependencies(new O(list0, set0, h0.emptyList(), T0.emptySet()));
    }

    public final void setDependencies(N n0) {
        A.checkNotNullParameter(n0, "dependencies");
        this.h = n0;
    }

    public final void setDependencies(ModuleDescriptorImpl[] arr_moduleDescriptorImpl) {
        A.checkNotNullParameter(arr_moduleDescriptorImpl, "descriptors");
        this.setDependencies(b0.toList(arr_moduleDescriptorImpl));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public boolean shouldSeeInternalsOf(U u0) {
        A.checkNotNullParameter(u0, "targetModule");
        if(A.areEqual(this, u0)) {
            return true;
        }
        N n0 = this.h;
        A.checkNotNull(n0);
        if(s0.contains(((O)n0).getModulesWhoseInternalsAreVisible(), u0)) {
            return true;
        }
        return this.getExpectedByModules().contains(u0) ? true : u0.getExpectedByModules().contains(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r
    public String toString() {
        String s = super.toString();
        A.checkNotNullExpressionValue(s, "super.toString()");
        return this.isValid() ? s : s + " !isValid";
    }
}

