package kotlinx.coroutines.rx2;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.m;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class RxFlowableKt.RX_HANDLER.1 extends FunctionReferenceImpl implements p {
    public static final RxFlowableKt.RX_HANDLER.1 INSTANCE;

    static {
        RxFlowableKt.RX_HANDLER.1.INSTANCE = new RxFlowableKt.RX_HANDLER.1();
    }

    public RxFlowableKt.RX_HANDLER.1() {
        super(2, g.class, "handleUndeliverableException", "handleUndeliverableException(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", 1);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((Throwable)object0), ((m)object1));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0, m m0) {
        g.handleUndeliverableException(throwable0, m0);
    }
}

