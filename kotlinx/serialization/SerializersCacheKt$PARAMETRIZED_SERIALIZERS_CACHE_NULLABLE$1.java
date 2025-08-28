package kotlinx.serialization;

import U7.a;
import U7.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00062\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/reflect/d;", "", "clazz", "", "Lkotlin/reflect/A;", "types", "Lkotlinx/serialization/b;", "invoke", "(Lkotlin/reflect/d;Ljava/util/List;)Lkotlinx/serialization/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.1 extends Lambda implements p {
    public static final SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.1 INSTANCE;

    static {
        SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.1.INSTANCE = new SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.1();
    }

    public SerializersCacheKt.PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((d)object0), ((List)object1));
    }

    public final b invoke(d d0, List list0) {
        A.checkNotNullParameter(d0, "clazz");
        A.checkNotNullParameter(list0, "types");
        List list1 = j.serializersForParameters(SerializersModuleBuildersKt.EmptySerializersModule(), list0, true);
        A.checkNotNull(list1);
        b b0 = j.parametrizedSerializerOrNull(d0, list1, new a() {
            final List $types;

            {
                this.$types = list0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final f invoke() {
                return ((kotlin.reflect.A)this.$types.get(0)).getClassifier();
            }
        });
        if(b0 != null) {
            b b1 = I8.a.getNullable(b0);
            return b1 == null ? null : b1;
        }
        return null;
    }
}

