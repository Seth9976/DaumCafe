package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.Collection;
import kotlin.collections.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.utils.e;

public final class b implements e {
    public final boolean a;

    public b(boolean z) {
        super();
        this.a = z;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        c c0 = (c)object0;
        Collection collection0 = null;
        if(this.a) {
            c0 = c0 == null ? null : c0.getOriginal();
        }
        if(c0 != null) {
            collection0 = c0.getOverriddenDescriptors();
        }
        return collection0 == null ? h0.emptyList() : collection0;
    }
}

