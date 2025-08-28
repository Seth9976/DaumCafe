package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.utils.e;

public final class a implements e {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();
    }

    public a() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        Iterable iterable0 = ((i0)(((z0)object0))).getOverriddenDescriptors();
        Iterable iterable1 = new ArrayList(kotlin.collections.i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            ((ArrayList)iterable1).add(((i0)(((z0)object1))).getOriginal());
        }
        return iterable1;
    }
}

