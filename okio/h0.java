package okio;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;

public final class h0 extends j0 {
    @Override  // okio.j0
    public j0 deadlineNanoTime(long v) {
        return this;
    }

    @Override  // okio.j0
    public void throwIfReached() {
    }

    @Override  // okio.j0
    public j0 timeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "unit");
        return this;
    }
}

