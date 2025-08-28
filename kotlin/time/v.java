package kotlin.time;

public final class v implements B {
    public static final v INSTANCE;
    public static final long a;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.a = System.nanoTime();
    }

    public final long adjustReading-6QKq23U(long v, long v1) {
        return z.constructor-impl(u.saturatingAdd-NuflL3o(v, DurationUnit.NANOSECONDS, v1));
    }

    public final long differenceBetween-fRLX17w(long v, long v1) {
        return u.saturatingOriginsDiff(v, v1, DurationUnit.NANOSECONDS);
    }

    public final long elapsedFrom-6eNON_k(long v) {
        return u.saturatingDiff(System.nanoTime() - v.a, v, DurationUnit.NANOSECONDS);
    }

    @Override  // kotlin.time.B
    public e markNow() {
        return z.box-impl(this.markNow-z9LOYto());
    }

    @Override  // kotlin.time.B
    public x markNow() {
        return z.box-impl(this.markNow-z9LOYto());
    }

    public long markNow-z9LOYto() {
        return System.nanoTime() - v.a;
    }

    @Override
    public String toString() [...] // Inlined contents
}

