package okio.internal;

import java.io.IOException;
import kotlin.jvm.internal.A;
import okio.g0;
import okio.l;
import okio.z;

public final class f extends z {
    public final long c;
    public final boolean d;
    public long e;

    public f(g0 g00, long v, boolean z) {
        A.checkNotNullParameter(g00, "delegate");
        super(g00);
        this.c = v;
        this.d = z;
    }

    @Override  // okio.z
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        long v1 = this.e;
        long v2 = this.c;
        if(Long.compare(v1, v2) > 0) {
            v = 0L;
        }
        else if(this.d) {
            long v3 = v2 - v1;
            if(v3 == 0L) {
                return -1L;
            }
            v = Math.min(v, v3);
        }
        long v4 = super.read(l0, v);
        int v5 = Long.compare(v4, -1L);
        if(v5 != 0) {
            this.e += v4;
        }
        long v6 = this.e;
        if(v6 < v2 && v5 == 0 || v6 > v2) {
            if(v4 > 0L && v6 > v2) {
                long v7 = l0.size() - (this.e - v2);
                l l1 = new l();
                l1.writeAll(l0);
                l0.write(l1, v7);
                l1.clear();
            }
            throw new IOException("expected " + v2 + " bytes but got " + this.e);
        }
        return v4;
    }
}

