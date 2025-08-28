package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class v implements l {
    public final z b;

    public v(z z0) {
        super();
        this.b = z0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }

    public Collection invoke(i i0) {
        z z0 = this.b;
        if(i0 != null) {
            Object object0 = z0.d.getTypeConstructor().getSupertypes().iterator().next();
            o o0 = ((L)object0).getMemberScope();
            if(o0 != null) {
                return z0.b(i0, o0.getContributedFunctions(i0, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
            }
            z.a(9);
            throw null;
        }
        z0.getClass();
        z.a(8);
        throw null;
    }
}

