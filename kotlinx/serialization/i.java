package kotlinx.serialization;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.internal.E0;
import kotlinx.serialization.internal.o;
import kotlinx.serialization.internal.q0;

public abstract class i {
    public static final E0 a;
    public static final E0 b;
    public static final q0 c;
    public static final q0 d;

    static {
        i.a = o.createCache(SerializersCacheKt.SERIALIZERS_CACHE.1.INSTANCE);
        i.b = o.createCache(SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.1.INSTANCE);
        i.c = o.createParametrizedCache(SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE.1.INSTANCE);
        i.d = o.createParametrizedCache(SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.1.INSTANCE);
    }

    public static final b findCachedSerializer(d d0, boolean z) {
        A.checkNotNullParameter(d0, "clazz");
        if(!z) {
            b b0 = i.a.get(d0);
            return b0 == null ? null : b0;
        }
        return i.b.get(d0);
    }

    public static final Object findParametrizedCachedSerializer(d d0, List list0, boolean z) {
        A.checkNotNullParameter(d0, "clazz");
        A.checkNotNullParameter(list0, "types");
        return z ? i.d.get-gIAlu-s(d0, list0) : i.c.get-gIAlu-s(d0, list0);
    }
}

