package androidx.concurrent.futures;

import com.google.common.util.concurrent.l1;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

public final class o implements Runnable {
    public final l1 b;
    public final r c;

    public o(l1 l10, r r0) {
        A.checkParameterIsNotNull(l10, "futureToObserve");
        A.checkParameterIsNotNull(r0, "continuation");
        super();
        this.b = l10;
        this.c = r0;
    }

    public final r getContinuation() {
        return this.c;
    }

    public final l1 getFutureToObserve() {
        return this.b;
    }

    @Override
    public void run() {
        l1 l10 = this.b;
        boolean z = l10.isCancelled();
        r r0 = this.c;
        if(z) {
            q.cancel$default(r0, null, 1, null);
            return;
        }
        try {
            r0.resumeWith(Result.constructor-impl(h.g(l10)));
        }
        catch(ExecutionException executionException0) {
            r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(ListenableFutureKt.access$nonNullCause(executionException0))));
        }
    }
}

