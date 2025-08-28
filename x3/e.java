package x3;

public final class e {
    public static final e NO_TIMESTAMP_IN_RANGE_RESULT = null;
    public static final int TYPE_NO_TIMESTAMP = -3;
    public static final int TYPE_POSITION_OVERESTIMATED = -1;
    public static final int TYPE_POSITION_UNDERESTIMATED = -2;
    public static final int TYPE_TARGET_TIMESTAMP_FOUND;
    public final int a;
    public final long b;
    public final long c;

    static {
        e.NO_TIMESTAMP_IN_RANGE_RESULT = new e(-3, 0x8000000000000001L, -1L);
    }

    public e(int v, long v1, long v2) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    public static e overestimatedResult(long v, long v1) {
        return new e(-1, v, v1);
    }

    public static e targetFoundResult(long v) {
        return new e(0, 0x8000000000000001L, v);
    }

    public static e underestimatedResult(long v, long v1) {
        return new e(-2, v, v1);
    }
}

