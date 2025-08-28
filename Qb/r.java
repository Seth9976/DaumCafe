package Qb;

import kotlin.jvm.internal.A;
import okio.l;
import okio.n;
import okio.z;

public final class r extends z {
    public long c;
    public final s d;

    public r(n n0, s s0) {
        this.d = s0;
        super(n0);
    }

    @Override  // okio.z
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        long v1 = super.read(l0, v);
        s s0 = this.d;
        long v2 = s.access$getResponseBody$p(s0).contentLength();
        if(v1 == -1L) {
            this.c = v2;
        }
        else {
            this.c += v1;
        }
        ((q)s.access$getProgressListener$p(s0)).update(s.access$getUrl$p(s0), this.c, v2);
        return v1;
    }
}

