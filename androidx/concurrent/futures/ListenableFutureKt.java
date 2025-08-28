package androidx.concurrent.futures;

import O7.f;
import U7.l;
import com.google.common.util.concurrent.l1;
import java.util.concurrent.ExecutionException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;

public abstract class ListenableFutureKt {
    public static final Throwable access$nonNullCause(ExecutionException executionException0) {
        Throwable throwable0 = executionException0.getCause();
        if(throwable0 == null) {
            A.throwNpe();
        }
        return throwable0;
    }

    public static final Object await(l1 l10, d d0) {
        try {
            if(l10.isDone()) {
                return h.g(l10);
            }
        }
        catch(ExecutionException executionException0) {
            Throwable throwable0 = executionException0.getCause();
            if(throwable0 == null) {
                A.throwNpe();
            }
            throw throwable0;
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        l10.addListener(new o(l10, s0), DirectExecutor.INSTANCE);
        s0.invokeOnCancellation(new l(l10) {
            final l1 $this_await$inlined;

            {
                this.$this_await$inlined = l10;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$this_await$inlined.cancel(false);
            }
        });
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

