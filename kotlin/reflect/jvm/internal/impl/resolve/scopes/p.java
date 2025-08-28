package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import g8.b;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.name.i;

public abstract class p implements o {
    public p() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getClassifierNames() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public h getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Collection getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getFunctionNames() {
        Iterable iterable0 = this.getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.FUNCTIONS, kotlin.reflect.jvm.internal.impl.utils.l.alwaysTrue());
        Set set0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            if(object0 instanceof m0) {
                i i0 = ((r)(((m0)object0))).getName();
                A.checkNotNullExpressionValue(i0, "it.name");
                set0.add(i0);
            }
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public Set getVariableNames() {
        Iterable iterable0 = this.getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i.VARIABLES, kotlin.reflect.jvm.internal.impl.utils.l.alwaysTrue());
        Set set0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            if(object0 instanceof m0) {
                i i0 = ((r)(((m0)object0))).getName();
                A.checkNotNullExpressionValue(i0, "it.name");
                set0.add(i0);
            }
        }
        return set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.o
    public void recordLookup(i i0, b b0) {
        m.recordLookup(this, i0, b0);
    }
}

