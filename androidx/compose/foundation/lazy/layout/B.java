package androidx.compose.foundation.lazy.layout;

public final class b implements q0 {
    public static final int $stable;
    public final long a;

    public b(long v) {
        super();
        this.a = v;
    }

    @Override  // androidx.compose.foundation.lazy.layout.q0
    public long availableTimeNanos() {
        return Math.max(0L, this.a - System.nanoTime());
    }
}

