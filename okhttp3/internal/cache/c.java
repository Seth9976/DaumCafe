package okhttp3.internal.cache;

import ce.h;
import ce.i;
import java.io.IOException;
import kotlin.jvm.internal.A;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.Protocol;
import okhttp3.T;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.internal.connection.j;
import okhttp3.k;
import okhttp3.m;
import okhttp3.r;
import okhttp3.w0;
import okio.N;

public final class c implements h0 {
    public static final a Companion;
    public final m a;

    static {
        c.Companion = new a(null);
    }

    public c(m m0) {
        super();
        this.a = m0;
    }

    public final m getCache$okhttp() {
        return this.a;
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        D0 d04;
        T t0;
        A.checkNotNullParameter(e00, "chain");
        i i0 = (i)e00;
        r r0 = i0.call();
        m m0 = this.a;
        D0 d00 = m0 == null ? null : m0.get$okhttp(i0.request());
        g g0 = new f(System.currentTimeMillis(), i0.request(), d00).compute();
        w0 w00 = g0.getNetworkRequest();
        D0 d01 = g0.getCacheResponse();
        if(m0 != null) {
            m0.trackResponse$okhttp(g0);
        }
        j j0 = r0 instanceof j ? ((j)r0) : null;
        if(j0 == null) {
            t0 = T.NONE;
        }
        else {
            t0 = j0.getEventListener$okhttp();
            if(t0 == null) {
                t0 = T.NONE;
            }
        }
        if(d00 != null && d01 == null) {
            H0 h00 = d00.body();
            if(h00 != null) {
                Zd.c.closeQuietly(h00);
            }
        }
        if(w00 == null && d01 == null) {
            D0 d02 = new C0().request(i0.request()).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(Zd.c.EMPTY_RESPONSE).sentRequestAtMillis(-1L).receivedResponseAtMillis(System.currentTimeMillis()).build();
            t0.satisfactionFailure(r0, d02);
            return d02;
        }
        if(w00 == null) {
            A.checkNotNull(d01);
            D0 d03 = d01.newBuilder().cacheResponse(a.access$stripBody(c.Companion, d01)).build();
            t0.cacheHit(r0, d03);
            return d03;
        }
        if(d01 != null) {
            t0.cacheConditionalHit(r0, d01);
        }
        else if(m0 != null) {
            t0.cacheMiss(r0);
        }
        try {
            d04 = i0.proceed(w00);
        }
        catch(Throwable throwable0) {
            if(d00 != null) {
                H0 h01 = d00.body();
                if(h01 != null) {
                    Zd.c.closeQuietly(h01);
                }
            }
            throw throwable0;
        }
        if(d04 == null && d00 != null) {
            H0 h02 = d00.body();
            if(h02 != null) {
                Zd.c.closeQuietly(h02);
            }
        }
        if(d01 != null) {
            if(d04 != null && d04.code() == 304) {
                D0 d05 = d01.newBuilder().headers(a.access$combine(c.Companion, d01.headers(), d04.headers())).sentRequestAtMillis(d04.sentRequestAtMillis()).receivedResponseAtMillis(d04.receivedResponseAtMillis()).cacheResponse(a.access$stripBody(c.Companion, d01)).networkResponse(a.access$stripBody(c.Companion, d04)).build();
                H0 h03 = d04.body();
                A.checkNotNull(h03);
                h03.close();
                A.checkNotNull(m0);
                m0.trackConditionalCacheHit$okhttp();
                m0.update$okhttp(d01, d05);
                t0.cacheHit(r0, d05);
                return d05;
            }
            H0 h04 = d01.body();
            if(h04 != null) {
                Zd.c.closeQuietly(h04);
            }
        }
        A.checkNotNull(d04);
        D0 d06 = d04.newBuilder().cacheResponse(a.access$stripBody(c.Companion, d01)).networkResponse(a.access$stripBody(c.Companion, d04)).build();
        if(m0 != null) {
            if(ce.g.promisesBody(d06) && g.Companion.isCacheable(d06, w00)) {
                d d0 = m0.put$okhttp(d06);
                if(d0 != null) {
                    okio.e0 e01 = ((k)d0).body();
                    H0 h05 = d06.body();
                    A.checkNotNull(h05);
                    b b0 = new b(h05.source(), d0, N.buffer(e01));
                    String s = D0.header$default(d06, "Content-Type", null, 2, null);
                    long v = d06.body().contentLength();
                    d06 = d06.newBuilder().body(new ce.j(s, v, N.buffer(b0))).build();
                }
                if(d01 != null) {
                    t0.cacheMiss(r0);
                }
                return d06;
            }
            if(h.INSTANCE.invalidatesCache(w00.method())) {
                try {
                    m0.remove$okhttp(w00);
                }
                catch(IOException unused_ex) {
                }
            }
        }
        return d06;
    }
}

