package kotlin.reflect.jvm.internal;

import U7.l;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.A;
import kotlin.reflect.full.e;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\n\u0010\u0001\u001A\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/Class;", "it", "Lkotlin/reflect/A;", "invoke", "(Ljava/lang/Class;)Lkotlin/reflect/A;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.1 extends Lambda implements l {
    public static final CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.1 INSTANCE;

    static {
        CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.1.INSTANCE = new CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.1();
    }

    public CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Class)object0));
    }

    public final A invoke(Class class0) {
        kotlin.jvm.internal.A.checkNotNullParameter(class0, "it");
        return e.createType(c.getOrCreateKotlinClass(class0), h0.emptyList(), true, h0.emptyList());
    }
}

