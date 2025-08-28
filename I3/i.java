package i3;

public final class i {
    public long a;
    public long b;

    public i() {
        super();
        this.a = 0L;
        this.b = 0L;
    }

    public j build() {
        return new j(this.a, this.b);
    }

    public i setCurrentCacheSizeBytes(long v) {
        this.a = v;
        return this;
    }

    public i setMaxCacheSizeBytes(long v) {
        this.b = v;
        return this;
    }
}

