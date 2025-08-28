package androidx.work;

import com.google.common.util.concurrent.l1;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlinx.coroutines.r;

public final class s implements Runnable {
    public final r b;
    public final l1 c;

    public s(r r0, l1 l10) {
        this.b = r0;
        this.c = l10;
        super();
    }

    @Override
    public final void run() {
        r r0;
        try {
            r0 = this.b;
            r0.resumeWith(Result.constructor-impl(this.c.get()));
        }
        catch(Throwable throwable0) {
            Throwable throwable1 = throwable0.getCause();
            if(throwable1 == null) {
                throwable1 = throwable0;
            }
            if(throwable0 instanceof CancellationException) {
                r0.cancel(throwable1);
                return;
            }
            r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(throwable1)));
        }
    }
}

