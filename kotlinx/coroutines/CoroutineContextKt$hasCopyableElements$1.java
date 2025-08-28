package kotlinx.coroutines;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.k;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "result", "Lkotlin/coroutines/k;", "it", "invoke", "(ZLkotlin/coroutines/k;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class CoroutineContextKt.hasCopyableElements.1 extends Lambda implements p {
    public static final CoroutineContextKt.hasCopyableElements.1 INSTANCE;

    static {
        CoroutineContextKt.hasCopyableElements.1.INSTANCE = new CoroutineContextKt.hasCopyableElements.1();
    }

    public CoroutineContextKt.hasCopyableElements.1() {
        super(2);
    }

    public final Boolean invoke(boolean z, k k0) {
        return Boolean.valueOf(z);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((k)object1));
    }
}

