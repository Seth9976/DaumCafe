package androidx.lifecycle;

import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;
import kotlinx.coroutines.j0;

public final class a0 extends L {
    public final l dispatchQueue;

    public a0() {
        super();
        this.dispatchQueue = new l();
    }

    @Override  // kotlinx.coroutines.L
    public void dispatch(m m0, Runnable runnable0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(runnable0, "block");
        this.dispatchQueue.dispatchAndEnqueue(m0, runnable0);
    }

    @Override  // kotlinx.coroutines.L
    public boolean isDispatchNeeded(m m0) {
        A.checkNotNullParameter(m0, "context");
        return j0.getMain().getImmediate().isDispatchNeeded(m0) ? true : !this.dispatchQueue.canRun();
    }
}

