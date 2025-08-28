package de;

import Zd.c;
import androidx.compose.ui.contentcapture.a;
import ce.f;
import ce.k;
import ce.o;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy.Type;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.Z;
import okhttp3.d0;
import okhttp3.internal.connection.n;
import okhttp3.t0;
import okhttp3.w0;
import okio.e0;
import okio.g0;
import okio.j0;
import okio.m;

public final class j implements f {
    public static final de.f Companion;
    public final t0 a;
    public final n b;
    public final okio.n c;
    public final m d;
    public int e;
    public final b f;
    public Z g;

    static {
        j.Companion = new de.f(null);
    }

    public j(t0 t00, n n0, okio.n n1, m m0) {
        A.checkNotNullParameter(n0, "connection");
        A.checkNotNullParameter(n1, "source");
        A.checkNotNullParameter(m0, "sink");
        super();
        this.a = t00;
        this.b = n0;
        this.c = n1;
        this.d = m0;
        this.f = new b(n1);
    }

    public final g a(long v) {
        if(this.e != 4) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        this.e = 5;
        return new g(this, v);
    }

    public static final void access$detachTimeout(j j0, okio.A a0) {
        j0.getClass();
        j0 j00 = a0.delegate();
        a0.setDelegate(j0.NONE);
        j00.clearDeadline();
        j00.clearTimeout();
    }

    public static final t0 access$getClient$p(j j0) {
        return j0.a;
    }

    public static final b access$getHeadersReader$p(j j0) {
        return j0.f;
    }

    public static final m access$getSink$p(j j0) {
        return j0.d;
    }

    public static final okio.n access$getSource$p(j j0) {
        return j0.c;
    }

    public static final int access$getState$p(j j0) {
        return j0.e;
    }

    public static final Z access$getTrailers$p(j j0) {
        return j0.g;
    }

    public static final void access$setState$p(j j0, int v) {
        j0.e = v;
    }

    public static final void access$setTrailers$p(j j0, Z z0) {
        j0.g = z0;
    }

    @Override  // ce.f
    public void cancel() {
        this.getConnection().cancel();
    }

    @Override  // ce.f
    public e0 createRequestBody(w0 w00, long v) {
        A.checkNotNullParameter(w00, "request");
        boolean z = w00.body() == null;
        if(N.equals("chunked", w00.header("Transfer-Encoding"), true)) {
            if(this.e != 1) {
                throw new IllegalStateException(("state: " + this.e).toString());
            }
            this.e = 2;
            return new d(this);
        }
        if(v == -1L) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if(this.e != 1) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        this.e = 2;
        return new h(this);
    }

    @Override  // ce.f
    public void finishRequest() {
        this.d.flush();
    }

    @Override  // ce.f
    public void flushRequest() {
        this.d.flush();
    }

    @Override  // ce.f
    public n getConnection() {
        return this.b;
    }

    public final boolean isClosed() {
        return this.e == 6;
    }

    @Override  // ce.f
    public g0 openResponseBodySource(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        if(!ce.g.promisesBody(d00)) {
            return this.a(0L);
        }
        if(N.equals("chunked", D0.header$default(d00, "Transfer-Encoding", null, 2, null), true)) {
            d0 d01 = d00.request().url();
            if(this.e != 4) {
                throw new IllegalStateException(("state: " + this.e).toString());
            }
            this.e = 5;
            return new e(this, d01);
        }
        long v = c.headersContentLength(d00);
        if(v != -1L) {
            return this.a(v);
        }
        if(this.e != 4) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        this.e = 5;
        this.getConnection().noNewExchanges$okhttp();
        return new i(this);
    }

    @Override  // ce.f
    public C0 readResponseHeaders(boolean z) {
        b b0 = this.f;
        if(this.e != 1 && (this.e != 2 && this.e != 3)) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        try {
            String s = b0.readLine();
            o o0 = o.Companion.parse(s);
            C0 c00 = new C0().protocol(o0.protocol).code(o0.code).message(o0.message).headers(b0.readHeaders());
            if(z && o0.code == 100) {
                return null;
            }
            int v = o0.code;
            if(v == 100) {
                this.e = 3;
                return c00;
            }
            if(102 <= v && v < 200) {
                this.e = 3;
                return c00;
            }
            this.e = 4;
            return c00;
        }
        catch(EOFException eOFException0) {
        }
        throw new IOException(a.D("unexpected end of stream on ", this.getConnection().route().address().url().redact()), eOFException0);
    }

    @Override  // ce.f
    public long reportedContentLength(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        if(!ce.g.promisesBody(d00)) {
            return 0L;
        }
        return N.equals("chunked", D0.header$default(d00, "Transfer-Encoding", null, 2, null), true) ? -1L : c.headersContentLength(d00);
    }

    public final void skipConnectBody(D0 d00) {
        A.checkNotNullParameter(d00, "response");
        long v = c.headersContentLength(d00);
        if(v == -1L) {
            return;
        }
        g g0 = this.a(v);
        c.skipAll(g0, 0x7FFFFFFF, TimeUnit.MILLISECONDS);
        g0.close();
    }

    @Override  // ce.f
    public Z trailers() {
        if(this.e != 6) {
            throw new IllegalStateException("too early; can\'t read the trailers yet");
        }
        return this.g == null ? c.EMPTY_HEADERS : this.g;
    }

    public final void writeRequest(Z z0, String s) {
        A.checkNotNullParameter(z0, "headers");
        A.checkNotNullParameter(s, "requestLine");
        if(this.e != 0) {
            throw new IllegalStateException(("state: " + this.e).toString());
        }
        m m0 = this.d;
        m0.writeUtf8(s).writeUtf8("\r\n");
        int v = z0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            m0.writeUtf8(z0.name(v1)).writeUtf8(": ").writeUtf8(z0.value(v1)).writeUtf8("\r\n");
        }
        m0.writeUtf8("\r\n");
        this.e = 1;
    }

    @Override  // ce.f
    public void writeRequestHeaders(w0 w00) {
        A.checkNotNullParameter(w00, "request");
        Proxy.Type proxy$Type0 = this.getConnection().route().proxy().type();
        A.checkNotNullExpressionValue(proxy$Type0, "connection.route().proxy.type()");
        this.writeRequest(w00.headers(), k.INSTANCE.get(w00, proxy$Type0));
    }
}

