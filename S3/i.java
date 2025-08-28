package S3;

import Q3.g0;
import Q3.h0;
import j4.a;
import r3.F;
import v3.e;

public final class i implements h0 {
    public final g0 b;
    public final int c;
    public boolean d;
    public final k e;
    public final k parent;

    public i(k k0, k k1, g0 g00, int v) {
        this.e = k0;
        super();
        this.parent = k1;
        this.b = g00;
        this.c = v;
    }

    public final void a() {
        if(!this.d) {
            this.e.g.downstreamFormatChanged(this.e.b[this.c], this.e.c[this.c], 0, null, this.e.s);
            this.d = true;
        }
    }

    // 去混淆评级： 低(20)
    @Override  // Q3.h0
    public boolean isReady() {
        return !this.e.d() && this.b.isReady(this.e.v);
    }

    @Override  // Q3.h0
    public void maybeThrowError() {
    }

    @Override  // Q3.h0
    public int readData(F f0, e e0, boolean z) {
        k k0 = this.e;
        if(k0.d()) {
            return -3;
        }
        this.a();
        return this.b.read(f0, e0, z, k0.v, k0.u);
    }

    public void release() {
        a.checkState(this.e.d[this.c]);
        this.e.d[this.c] = false;
    }

    @Override  // Q3.h0
    public int skipData(long v) {
        k k0 = this.e;
        if(k0.d()) {
            return 0;
        }
        this.a();
        return !k0.v || v <= this.b.getLargestQueuedTimestampUs() ? this.b.advanceTo(v) : this.b.advanceToEnd();
    }
}

