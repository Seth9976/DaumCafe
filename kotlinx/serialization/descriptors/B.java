package kotlinx.serialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.internal.C0;
import kotlinx.serialization.modules.e;
import kotlinx.serialization.modules.f;

public abstract class b {
    public static final d getCapturedKClass(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        if(r0 instanceof c) {
            return ((c)r0).kClass;
        }
        return r0 instanceof C0 ? b.getCapturedKClass(((C0)r0).getOriginal$kotlinx_serialization_core()) : null;
    }

    public static void getCapturedKClass$annotations(r r0) {
    }

    public static final r getContextualDescriptor(f f0, r r0) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(r0, "descriptor");
        d d0 = b.getCapturedKClass(r0);
        if(d0 != null) {
            kotlinx.serialization.b b0 = f.getContextual$default(f0, d0, null, 2, null);
            return b0 == null ? null : b0.getDescriptor();
        }
        return null;
    }

    public static final List getPolymorphicDescriptors(f f0, r r0) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(r0, "descriptor");
        d d0 = b.getCapturedKClass(r0);
        if(d0 == null) {
            return h0.emptyList();
        }
        Map map0 = (Map)((e)f0).polyBase2Serializers.get(d0);
        Collection collection0 = map0 == null ? null : map0.values();
        if(collection0 == null) {
            collection0 = h0.emptyList();
        }
        List list0 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            list0.add(((kotlinx.serialization.b)object0).getDescriptor());
        }
        return list0;
    }

    public static final r withContext(r r0, d d0) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(d0, "context");
        return new c(r0, d0);
    }
}

