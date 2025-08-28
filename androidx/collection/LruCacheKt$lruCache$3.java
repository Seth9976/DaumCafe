package androidx.collection;

import U7.r;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000B\u001A\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0005\u001A\u00028\u00002\u0006\u0010\u0006\u001A\u00028\u00012\b\u0010\u0007\u001A\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "K", "V", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Lkotlin/L;", "invoke", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class LruCacheKt.lruCache.3 extends Lambda implements r {
    public static final LruCacheKt.lruCache.3 INSTANCE;

    static {
        LruCacheKt.lruCache.3.INSTANCE = new LruCacheKt.lruCache.3();
    }

    public LruCacheKt.lruCache.3() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((Boolean)object0).booleanValue(), object1, object2, object3);
        return L.INSTANCE;
    }

    public final void invoke(boolean z, Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(object0, "<anonymous parameter 1>");
        A.checkNotNullParameter(object1, "<anonymous parameter 2>");
    }
}

