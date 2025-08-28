package U3;

public final class q extends r {
    public final long d;
    public final long e;

    public q() {
        this(null, 1L, 0L, 0L, 0L);
    }

    public q(i i0, long v, long v1, long v2, long v3) {
        super(i0, v, v1);
        this.d = v2;
        this.e = v3;
    }

    public i getIndex() {
        return this.e > 0L ? new i(null, this.d, this.e) : null;
    }
}

