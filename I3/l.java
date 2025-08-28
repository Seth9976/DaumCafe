package i3;

import Y5.e;

public final class l {
    public final long a;
    public final long b;
    public static final l c;

    static {
        l.c = new k().build();
    }

    public l(long v, long v1) {
        super();
        this.a = v;
        this.b = v1;
    }

    public static l getDefaultInstance() {
        return l.c;
    }

    @e(tag = 2)
    public long getEndMs() {
        return this.b;
    }

    @e(tag = 1)
    public long getStartMs() {
        return this.a;
    }

    public static k newBuilder() {
        return new k();
    }
}

