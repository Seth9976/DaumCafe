package kotlinx.coroutines.reactive;

import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.P;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "t", "Lkotlin/coroutines/m;", "ctx", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;Lkotlin/coroutines/m;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PublishKt.DEFAULT_HANDLER.1 extends Lambda implements p {
    public static final PublishKt.DEFAULT_HANDLER.1 INSTANCE;

    static {
        PublishKt.DEFAULT_HANDLER.1.INSTANCE = new PublishKt.DEFAULT_HANDLER.1();
    }

    public PublishKt.DEFAULT_HANDLER.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((Throwable)object0), ((m)object1));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0, m m0) {
        if(!(throwable0 instanceof CancellationException)) {
            P.handleCoroutineException(m0, throwable0);
        }
    }
}

