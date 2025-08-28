package kotlinx.coroutines.future;

import U7.l;
import java.util.concurrent.CompletableFuture;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "cause", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class FutureKt.asCompletableFuture.2 extends Lambda implements l {
    final CompletableFuture $future;

    public FutureKt.asCompletableFuture.2(CompletableFuture completableFuture0) {
        this.$future = completableFuture0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        if(throwable0 == null) {
            this.$future.complete(L.INSTANCE);
            return;
        }
        this.$future.completeExceptionally(throwable0);
    }
}

