package okhttp3.internal.cache;

import Zd.c;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import okhttp3.k;
import okio.g0;
import okio.j0;
import okio.l;
import okio.m;
import okio.n;

public final class b implements g0 {
    public boolean b;
    public final n c;
    public final d d;
    public final m e;

    public b(n n0, d d0, m m0) {
        super();
        this.c = n0;
        this.d = d0;
        this.e = m0;
    }

    @Override  // okio.g0
    public void close() {
        if(!this.b && !c.discard(this, 100, TimeUnit.MILLISECONDS)) {
            this.b = true;
            ((k)this.d).abort();
        }
        this.c.close();
    }

    @Override  // okio.g0
    public long read(l l0, long v) {
        m m0;
        long v1;
        A.checkNotNullParameter(l0, "sink");
        try {
            v1 = this.c.read(l0, v);
            m0 = this.e;
        }
        catch(IOException iOException0) {
            if(!this.b) {
                this.b = true;
                ((k)this.d).abort();
            }
            throw iOException0;
        }
        if(Long.compare(v1, -1L) == 0) {
            if(!this.b) {
                this.b = true;
                m0.close();
            }
            return -1L;
        }
        l0.copyTo(m0.getBuffer(), l0.size() - v1, v1);
        m0.emitCompleteSegments();
        return v1;
    }

    @Override  // okio.g0
    public j0 timeout() {
        return this.c.timeout();
    }
}

