package kotlinx.coroutines.future;

import U7.l;
import java.util.concurrent.CompletableFuture;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class FutureKt.await.2.1 extends Lambda implements l {
    final a $consumer;
    final CompletableFuture $future;

    public FutureKt.await.2.1(CompletableFuture completableFuture0, a a0) {
        this.$future = completableFuture0;
        this.$consumer = a0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        this.$future.cancel(false);
        this.$consumer.cont = null;
    }
}

