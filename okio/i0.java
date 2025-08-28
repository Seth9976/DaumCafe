package okio;

import kotlin.jvm.internal.s;

public final class i0 {
    public i0(s s0) {
        super();
    }

    public final long minTimeout(long v, long v1) {
        return v != 0L && (v1 == 0L || v < v1) ? v : v1;
    }
}

