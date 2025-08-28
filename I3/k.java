package i3;

public final class k {
    public long a;
    public long b;

    public k() {
        super();
        this.a = 0L;
        this.b = 0L;
    }

    public l build() {
        return new l(this.a, this.b);
    }

    public k setEndMs(long v) {
        this.b = v;
        return this;
    }

    public k setStartMs(long v) {
        this.a = v;
        return this;
    }
}

