package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class x implements a {
    public final z b;

    public x(z z0) {
        super();
        this.b = z0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public Collection invoke() {
        z z0 = this.b;
        z0.getClass();
        Collection collection0 = new HashSet();
        for(Object object0: ((Set)z0.d.k.invoke())) {
            collection0.addAll(z0.getContributedFunctions(((i)object0), NoLookupLocation.FOR_NON_TRACKED_SCOPE));
            collection0.addAll(z0.getContributedVariables(((i)object0), NoLookupLocation.FOR_NON_TRACKED_SCOPE));
        }
        return collection0;
    }
}

