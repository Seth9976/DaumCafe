package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import i8.u;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.o;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.storage.a;
import kotlin.reflect.jvm.internal.impl.storage.i;
import kotlin.reflect.jvm.internal.impl.storage.v;

public final class f implements c0 {
    public final g a;
    public final a b;

    public f(kotlin.reflect.jvm.internal.impl.load.java.lazy.a a0) {
        A.checkNotNullParameter(a0, "components");
        super();
        l l0 = o.lazyOf(null);
        g g0 = new g(a0, j.INSTANCE, l0);
        this.a = g0;
        this.b = ((v)g0.getStorageManager()).createCacheWithNotNullValues();
    }

    public final LazyJavaPackageFragment a(d d0) {
        u u0 = kotlin.reflect.jvm.internal.impl.load.java.l.findPackage$default(this.a.getComponents().getFinder(), d0, false, 2, null);
        if(u0 == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider.getPackageFragment.1 lazyJavaPackageFragmentProvider$getPackageFragment$10 = new LazyJavaPackageFragmentProvider.getPackageFragment.1(this, u0);
        return (LazyJavaPackageFragment)((i)this.b).computeIfAbsent(d0, lazyJavaPackageFragmentProvider$getPackageFragment$10);
    }

    public static final g access$getC$p(f f0) {
        return f0.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public void collectPackageFragments(d d0, Collection collection0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(collection0, "packageFragments");
        kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(collection0, this.a(d0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    @kotlin.f
    public List getPackageFragments(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return h0.listOfNotNull(this.a(d0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public Collection getSubPackagesOf(d d0, U7.l l0) {
        return this.getSubPackagesOf(d0, l0);
    }

    public List getSubPackagesOf(d d0, U7.l l0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(l0, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragment0 = this.a(d0);
        List list0 = lazyJavaPackageFragment0 == null ? null : lazyJavaPackageFragment0.getSubPackageFqNames$descriptors_jvm();
        return list0 == null ? h0.emptyList() : list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public boolean isEmpty(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return kotlin.reflect.jvm.internal.impl.load.java.l.findPackage$default(this.a.getComponents().getFinder(), d0, false, 2, null) == null;
    }

    @Override
    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.a.getComponents().getModule();
    }
}

