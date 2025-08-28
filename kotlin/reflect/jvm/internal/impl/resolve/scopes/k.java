package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import g8.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class k extends p {
    public final o a;

    public k(o o0) {
        A.checkNotNullParameter(o0, "workerScope");
        super();
        this.a = o0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getClassifierNames() {
        return this.a.getClassifierNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        h h0 = this.a.getContributedClassifier(i0, b0);
        if(h0 != null) {
            f f0 = h0 instanceof f ? ((f)h0) : null;
            if(f0 != null) {
                return f0;
            }
            if(h0 instanceof u0) {
                return (u0)h0;
            }
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        return this.getContributedDescriptors(i0, l0);
    }

    public List getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        kotlin.reflect.jvm.internal.impl.resolve.scopes.i i1 = i0.restrictedToKindsOrNull(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.Companion.getCLASSIFIERS_MASK());
        if(i1 == null) {
            return h0.emptyList();
        }
        Iterable iterable0 = this.a.getContributedDescriptors(i1, l0);
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.i) {
                list0.add(object0);
            }
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getFunctionNames() {
        return this.a.getFunctionNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getVariableNames() {
        return this.a.getVariableNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public void recordLookup(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        this.a.recordLookup(i0, b0);
    }

    @Override
    public String toString() {
        return "Classes from " + this.a;
    }
}

