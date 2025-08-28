package kotlinx.coroutines;

import kotlin.coroutines.d;
import kotlinx.coroutines.internal.J;

public final class y1 extends J implements Runnable {
    public final long time;

    public y1(long v, d d0) {
        super(d0.getContext(), d0);
        this.time = v;
    }

    @Override  // kotlinx.coroutines.a
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core() + "(timeMillis=" + this.time + ')';
    }

    @Override
    public void run() {
        e0 e00 = DelayKt.getDelay(this.getContext());
        this.cancelCoroutine(TimeoutKt.TimeoutCancellationException(this.time, e00, this));
    }
}

