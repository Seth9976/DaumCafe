package x3;

public final class a implements C {
    public final d a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public a(d d0, long v, long v1, long v2, long v3, long v4, long v5) {
        super();
        this.a = d0;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.g = v5;
    }

    @Override  // x3.C
    public long getDurationUs() {
        return this.b;
    }

    @Override  // x3.C
    public A getSeekPoints(long v) {
        return new A(new D(v, c.a(this.a.timeUsToTargetTime(v), this.c, this.d, this.e, this.f, this.g)));
    }

    @Override  // x3.C
    public boolean isSeekable() {
        return true;
    }

    public long timeUsToTargetTime(long v) {
        return this.a.timeUsToTargetTime(v);
    }
}

