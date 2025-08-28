package i4;

import h4.f;
import h4.g;

public final class d implements f {
    public final b a;
    public final long b;
    public final int c;

    public d(b b0, long v) {
        this(b0, v, 0x5000);
    }

    public d(b b0, long v, int v1) {
        super();
        this.a = b0;
        this.b = v;
        this.c = v1;
    }

    @Override  // h4.f
    public g createDataSink() {
        return new c(this.a, this.b, this.c);
    }
}

