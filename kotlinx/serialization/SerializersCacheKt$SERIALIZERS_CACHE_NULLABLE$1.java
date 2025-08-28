package kotlinx.serialization;

import I8.a;
import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\u0010\u0001\u001A\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/reflect/d;", "it", "Lkotlinx/serialization/b;", "", "invoke", "(Lkotlin/reflect/d;)Lkotlinx/serialization/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.1 extends Lambda implements l {
    public static final SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.1 INSTANCE;

    static {
        SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.1.INSTANCE = new SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.1();
    }

    public SerializersCacheKt.SERIALIZERS_CACHE_NULLABLE.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((d)object0));
    }

    public final b invoke(d d0) {
        A.checkNotNullParameter(d0, "it");
        b b0 = j.serializerOrNull(d0);
        if(b0 != null) {
            b b1 = a.getNullable(b0);
            return b1 == null ? null : b1;
        }
        return null;
    }
}

