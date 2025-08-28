package i3;

import Y5.e;

public final class j {
    public final long a;
    public final long b;
    public static final j c;

    static {
        j.c = new i().build();
    }

    public j(long v, long v1) {
        super();
        this.a = v;
        this.b = v1;
    }

    @e(tag = 1)
    public long getCurrentCacheSizeBytes() {
        return this.a;
    }

    public static j getDefaultInstance() {
        return j.c;
    }

    @e(tag = 2)
    public long getMaxCacheSizeBytes() {
        return this.b;
    }

    public static i newBuilder() {
        return new i();
    }
}

