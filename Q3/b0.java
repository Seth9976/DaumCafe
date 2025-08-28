package Q3;

import android.net.Uri;
import h4.N;
import h4.h;
import h4.i;
import h4.z;
import w3.p;
import x3.m;
import x3.q;

public final class b0 extends b implements V {
    public static final int DEFAULT_LOADING_CHECK_INTERVAL_BYTES = 0x100000;
    public final Uri f;
    public final h g;
    public final q h;
    public final p i;
    public final z j;
    public final String k;
    public final int l;
    public final Object m;
    public long n;
    public boolean o;
    public boolean p;
    public N q;

    public b0(Uri uri0, h h0, q q0, p p0, z z0, String s, int v, Object object0) {
        super();
        this.f = uri0;
        this.g = h0;
        this.h = q0;
        this.i = p0;
        this.j = z0;
        this.k = s;
        this.l = v;
        this.n = 0x8000000000000001L;
        this.m = object0;
    }

    @Override  // Q3.b
    public C createPeriod(D d0, h4.b b0, long v) {
        i i0 = this.g.createDataSource();
        N n0 = this.q;
        if(n0 != null) {
            i0.addTransferListener(n0);
        }
        m[] arr_m = this.h.createExtractors();
        M m0 = this.c.withParameters(0, d0, 0L);
        return new Z(this.f, i0, arr_m, this.i, this.j, m0, this, b0, this.k, this.l);
    }

    @Override  // Q3.b
    public Object getTag() {
        return this.m;
    }

    @Override  // Q3.b
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override  // Q3.V
    public void onSourceInfoRefreshed(long v, boolean z, boolean z1) {
        if(v == 0x8000000000000001L) {
            v = this.n;
        }
        if(this.n == v && this.o == z && this.p == z1) {
            return;
        }
        this.n = v;
        this.o = z;
        this.p = z1;
        this.c(new m0(this.n, this.o, false, this.p, null, this.m));
    }

    @Override  // Q3.b
    public final void prepareSourceInternal(N n0) {
        this.q = n0;
        this.i.prepare();
        this.n = this.n;
        this.o = this.o;
        this.p = this.p;
        this.c(new m0(this.n, this.o, false, this.p, null, this.m));
    }

    @Override  // Q3.b
    public void releasePeriod(C c0) {
        ((Z)c0).release();
    }

    @Override  // Q3.b
    public final void releaseSourceInternal() {
        this.i.release();
    }
}

