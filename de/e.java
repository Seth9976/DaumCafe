package de;

import ce.g;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import okhttp3.Z;
import okhttp3.d0;
import okhttp3.t0;
import okio.l;

public final class e extends c {
    public final d0 e;
    public long f;
    public boolean g;
    public final j h;

    public e(j j0, d0 d00) {
        A.checkNotNullParameter(d00, "url");
        this.h = j0;
        super(j0);
        this.e = d00;
        this.f = -1L;
        this.g = true;
    }

    @Override  // de.c
    public void close() {
        if(this.c) {
            return;
        }
        if(this.g && !Zd.c.discard(this, 100, TimeUnit.MILLISECONDS)) {
            this.h.getConnection().noNewExchanges$okhttp();
            this.responseBodyComplete();
        }
        this.c = true;
    }

    @Override  // de.c
    public long read(l l0, long v) {
        A.checkNotNullParameter(l0, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(B.e.m(v, "byteCount < 0: ").toString());
        }
        if(this.c) {
            throw new IllegalStateException("closed");
        }
        if(!this.g) {
            return -1L;
        }
        long v1 = this.f;
        j j0 = this.h;
        if(Long.compare(v1, 0L) == 0 || v1 == -1L) {
            if(v1 != -1L) {
                j.access$getSource$p(j0).readUtf8LineStrict();
            }
            try {
                this.f = j.access$getSource$p(j0).readHexadecimalUnsignedLong();
                String s = T.trim(j.access$getSource$p(j0).readUtf8LineStrict()).toString();
                if(this.f < 0L || s.length() > 0 && !N.startsWith$default(s, ";", false, 2, null)) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f + s + '\"');
                }
            }
            catch(NumberFormatException numberFormatException0) {
                throw new ProtocolException(numberFormatException0.getMessage());
            }
            if(this.f == 0L) {
                this.g = false;
                j.access$setTrailers$p(j0, j.access$getHeadersReader$p(j0).readHeaders());
                t0 t00 = j.access$getClient$p(j0);
                A.checkNotNull(t00);
                Z z0 = j.access$getTrailers$p(j0);
                A.checkNotNull(z0);
                g.receiveHeaders(t00.cookieJar(), this.e, z0);
                this.responseBodyComplete();
            }
            if(!this.g) {
                return -1L;
            }
        }
        long v2 = super.read(l0, Math.min(v, this.f));
        if(v2 != -1L) {
            this.f -= v2;
            return v2;
        }
        j0.getConnection().noNewExchanges$okhttp();
        ProtocolException protocolException0 = new ProtocolException("unexpected end of stream");
        this.responseBodyComplete();
        throw protocolException0;
    }
}

