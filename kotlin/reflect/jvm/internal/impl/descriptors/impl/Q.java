package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class q implements c0 {
    public final List a;
    public final String b;

    public q(List list0, String s) {
        A.checkNotNullParameter(list0, "providers");
        A.checkNotNullParameter(s, "debugName");
        super();
        this.a = list0;
        this.b = s;
        list0.size();
        s0.toSet(list0).size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public void collectPackageFragments(d d0, Collection collection0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(collection0, "packageFragments");
        for(Object object0: this.a) {
            b0.collectPackageFragmentsOptimizedIfPossible(((a0)object0), d0, collection0);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    @f
    public List getPackageFragments(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.a) {
            b0.collectPackageFragmentsOptimizedIfPossible(((a0)object0), d0, arrayList0);
        }
        return s0.toList(arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public Collection getSubPackagesOf(d d0, l l0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(l0, "nameFilter");
        Collection collection0 = new HashSet();
        for(Object object0: this.a) {
            ((AbstractCollection)collection0).addAll(((a0)object0).getSubPackagesOf(d0, l0));
        }
        return collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public boolean isEmpty(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        Iterable iterable0 = this.a;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(!b0.isEmpty(((a0)object0), d0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return this.b;
    }
}

