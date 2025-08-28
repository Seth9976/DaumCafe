package androidx.lifecycle;

import kotlin.jvm.internal.A;

public final class b0 implements Runnable {
    public final h0 b;

    public b0(h0 h00) {
        super();
        this.b = h00;
    }

    @Override
    public final void run() {
        A.checkNotNullParameter(this.b, "this$0");
        this.b.dispatchPauseIfNeeded$lifecycle_process_release();
        this.b.dispatchStopIfNeeded$lifecycle_process_release();
    }
}

