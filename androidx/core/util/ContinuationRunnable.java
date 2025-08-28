package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\b\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\u000B\u0010\fR\u001A\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000E"}, d2 = {"Landroidx/core/util/ContinuationRunnable;", "Ljava/lang/Runnable;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlin/coroutines/d;", "Lkotlin/L;", "continuation", "<init>", "(Lkotlin/coroutines/d;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "Lkotlin/coroutines/d;", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ContinuationRunnable extends AtomicBoolean implements Runnable {
    private final d continuation;

    public ContinuationRunnable(d d0) {
        super(false);
        this.continuation = d0;
    }

    @Override
    public void run() {
        if(this.compareAndSet(false, true)) {
            this.continuation.resumeWith(L.INSTANCE);
        }
    }

    @Override
    public String toString() {
        return "ContinuationRunnable(ran = " + this.get() + ')';
    }
}

