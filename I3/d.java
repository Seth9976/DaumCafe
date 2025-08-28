package i3;

import Y5.e;

public final class d {
    public final j a;
    public static final d b;

    static {
        d.b = new c().build();
    }

    public d(j j0) {
        super();
        this.a = j0;
    }

    public static d getDefaultInstance() {
        return d.b;
    }

    public j getStorageMetrics() {
        return this.a == null ? j.getDefaultInstance() : this.a;
    }

    @e(tag = 1)
    public j getStorageMetricsInternal() {
        return this.a;
    }

    public static c newBuilder() {
        return new c();
    }
}

