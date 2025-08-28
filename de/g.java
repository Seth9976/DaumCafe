package de;

import B.e;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import okio.l;

public final class g extends c {
    public long e;
    public final j f;

    public g(j j0, long v) {
        this.f = j0;
        super(j0);
        this.e = v;
        if(v == 0L) {
            this.responseBodyComplete();
        }
    }

    @Override  // de.c
    public void close() {
        if(this.c) {
            return;
        }
        if(this.e != 0L && !Zd.c.discard(this, 100, TimeUnit.MILLISECONDS)) {
            this.f.getConnection().noNewExchanges$okhttp();
            this.responseBodyComplete();
        }
        this.c = true;
    }

    @Override  // de.c
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(e.m(v, "byteCount < 0: ").toString());
        }
        if(this.c) {
            throw new IllegalStateException("closed");
        }
        long v1 = this.e;
        if(Long.compare(v1, 0L) == 0) {
            return -1L;
        }
        long v2 = super.read(l0, Math.min(v1, v));
        if(v2 != -1L) {
            long v3 = this.e - v2;
            this.e = v3;
            if(v3 == 0L) {
                this.responseBodyComplete();
            }
            return v2;
        }
        this.f.getConnection().noNewExchanges$okhttp();
        ProtocolException protocolException0 = new ProtocolException("unexpected end of stream");
        this.responseBodyComplete();
        throw protocolException0;
    }
}

