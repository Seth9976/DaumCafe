package kotlinx.coroutines.future;

import U7.p;
import java.util.concurrent.CompletionException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.P;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u00032\u000E\u0010\u0004\u001A\n \u0002*\u0004\u0018\u0001H\u0003H\u00032\u000E\u0010\u0005\u001A\n \u0002*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "value", "exception", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class FutureKt.asDeferred.2 extends Lambda implements p {
    final A $result;

    public FutureKt.asDeferred.2(A a0) {
        this.$result = a0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(object0, ((Throwable)object1));
    }

    public final Object invoke(Object object0, Throwable throwable0) {
        try {
            if(throwable0 == null) {
                return Boolean.valueOf(((B)this.$result).complete(object0));
            }
            A a0 = this.$result;
            CompletionException completionException0 = throwable0 instanceof CompletionException ? ((CompletionException)throwable0) : null;
            if(completionException0 != null) {
                Throwable throwable2 = completionException0.getCause();
                if(throwable2 != null) {
                    throwable0 = throwable2;
                }
            }
            return Boolean.valueOf(((B)a0).completeExceptionally(throwable0));
        }
        catch(Throwable throwable1) {
        }
        P.handleCoroutineException(EmptyCoroutineContext.INSTANCE, throwable1);
        return L.INSTANCE;
    }
}

