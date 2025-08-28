package kotlin.reflect.jvm.internal;

import U7.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000B\u001A$\u0012\u001A\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u00022\n\u0010\u0001\u001A\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Ljava/lang/Class;", "it", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "", "Lkotlin/reflect/E;", "", "Lkotlin/reflect/jvm/internal/Key;", "Lkotlin/reflect/A;", "invoke", "(Ljava/lang/Class;)Ljava/util/concurrent/ConcurrentHashMap;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.1 extends Lambda implements l {
    public static final CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.1 INSTANCE;

    static {
        CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.1.INSTANCE = new CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.1();
    }

    public CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Class)object0));
    }

    public final ConcurrentHashMap invoke(Class class0) {
        A.checkNotNullParameter(class0, "it");
        return new ConcurrentHashMap();
    }
}

