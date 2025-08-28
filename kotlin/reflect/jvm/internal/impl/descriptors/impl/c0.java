package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.p;
import kotlin.reflect.jvm.internal.impl.utils.a;

public final class c0 extends p {
    public final U a;
    public final d b;

    public c0(U u0, d d0) {
        A.checkNotNullParameter(u0, "moduleDescriptor");
        A.checkNotNullParameter(d0, "fqName");
        super();
        this.a = u0;
        this.b = d0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getClassifierNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        if(!i0.acceptsKinds(i.Companion.getPACKAGES_MASK())) {
            return h0.emptyList();
        }
        d d0 = this.b;
        if(d0.isRoot() && i0.getExcludes().contains(e.INSTANCE)) {
            return h0.emptyList();
        }
        U u0 = this.a;
        Collection collection0 = u0.getSubPackagesOf(d0, l0);
        Collection collection1 = new ArrayList(collection0.size());
        for(Object object0: collection0) {
            kotlin.reflect.jvm.internal.impl.name.i i1 = ((d)object0).shortName();
            A.checkNotNullExpressionValue(i1, "subFqName.shortName()");
            if(((Boolean)l0.invoke(i1)).booleanValue()) {
                A.checkNotNullParameter(i1, "name");
                Object object1 = null;
                if(!i1.isSpecial()) {
                    d d1 = d0.child(i1);
                    A.checkNotNullExpressionValue(d1, "fqName.child(name)");
                    LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl0 = (LazyPackageViewDescriptorImpl)u0.getPackage(d1);
                    if(!lazyPackageViewDescriptorImpl0.isEmpty()) {
                        object1 = lazyPackageViewDescriptorImpl0;
                    }
                }
                a.addIfNotNull(collection1, object1);
            }
        }
        return collection1;
    }

    @Override
    public String toString() {
        return "subpackages of " + this.b + " from " + this.a;
    }
}

