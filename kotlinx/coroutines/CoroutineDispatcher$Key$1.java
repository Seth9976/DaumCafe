package kotlinx.coroutines;

import U7.l;
import kotlin.Metadata;
import kotlin.coroutines.k;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/coroutines/k;", "it", "Lkotlinx/coroutines/L;", "invoke", "(Lkotlin/coroutines/k;)Lkotlinx/coroutines/L;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class CoroutineDispatcher.Key.1 extends Lambda implements l {
    public static final CoroutineDispatcher.Key.1 INSTANCE;

    static {
        CoroutineDispatcher.Key.1.INSTANCE = new CoroutineDispatcher.Key.1();
    }

    public CoroutineDispatcher.Key.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k)object0));
    }

    // 去混淆评级： 低(20)
    public final L invoke(k k0) {
        return k0 instanceof L ? ((L)k0) : null;
    }
}

