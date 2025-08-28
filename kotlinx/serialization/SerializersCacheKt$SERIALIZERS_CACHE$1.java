package kotlinx.serialization;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\u0001\u001A\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/reflect/d;", "it", "Lkotlinx/serialization/b;", "", "invoke", "(Lkotlin/reflect/d;)Lkotlinx/serialization/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SerializersCacheKt.SERIALIZERS_CACHE.1 extends Lambda implements l {
    public static final SerializersCacheKt.SERIALIZERS_CACHE.1 INSTANCE;

    static {
        SerializersCacheKt.SERIALIZERS_CACHE.1.INSTANCE = new SerializersCacheKt.SERIALIZERS_CACHE.1();
    }

    public SerializersCacheKt.SERIALIZERS_CACHE.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((d)object0));
    }

    public final b invoke(d d0) {
        A.checkNotNullParameter(d0, "it");
        return j.serializerOrNull(d0);
    }
}

