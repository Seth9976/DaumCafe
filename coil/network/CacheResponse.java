package coil.network;

import U7.a;
import coil.util.q;
import kotlin.LazyThreadSafetyMode;
import kotlin.l;
import kotlin.n;
import okhttp3.D0;
import okhttp3.X;
import okhttp3.Z;
import okhttp3.j0;
import okhttp3.p;
import okio.m;

public final class CacheResponse {
    public final l a;
    public final l b;
    public final long c;
    public final long d;
    public final boolean e;
    public final Z f;

    public CacheResponse(D0 d00) {
        super();
        coil.network.CacheResponse.cacheControl.2 cacheResponse$cacheControl$20 = new coil.network.CacheResponse.cacheControl.2(this);
        this.a = n.lazy(LazyThreadSafetyMode.NONE, cacheResponse$cacheControl$20);
        coil.network.CacheResponse.contentType.2 cacheResponse$contentType$20 = new coil.network.CacheResponse.contentType.2(this);
        this.b = n.lazy(LazyThreadSafetyMode.NONE, cacheResponse$contentType$20);
        this.c = d00.sentRequestAtMillis();
        this.d = d00.receivedResponseAtMillis();
        this.e = d00.handshake() != null;
        this.f = d00.headers();
    }

    public CacheResponse(okio.n n0) {
        super();
        coil.network.CacheResponse.cacheControl.2 cacheResponse$cacheControl$20 = new a() {
            {
                CacheResponse.this = cacheResponse0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final p invoke() {
                return p.Companion.parse(CacheResponse.this.getResponseHeaders());
            }
        };
        this.a = n.lazy(LazyThreadSafetyMode.NONE, cacheResponse$cacheControl$20);
        coil.network.CacheResponse.contentType.2 cacheResponse$contentType$20 = new a() {
            {
                CacheResponse.this = cacheResponse0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final j0 invoke() {
                String s = CacheResponse.this.getResponseHeaders().get("Content-Type");
                return s == null ? null : j0.Companion.parse(s);
            }
        };
        this.b = n.lazy(LazyThreadSafetyMode.NONE, cacheResponse$contentType$20);
        this.c = Long.parseLong(n0.readUtf8LineStrict());
        this.d = Long.parseLong(n0.readUtf8LineStrict());
        this.e = Integer.parseInt(n0.readUtf8LineStrict()) > 0;
        int v1 = Integer.parseInt(n0.readUtf8LineStrict());
        X x0 = new X();
        for(int v = 0; v < v1; ++v) {
            q.addUnsafeNonAscii(x0, n0.readUtf8LineStrict());
        }
        this.f = x0.build();
    }

    public final p getCacheControl() {
        return (p)this.a.getValue();
    }

    public final j0 getContentType() {
        return (j0)this.b.getValue();
    }

    public final long getReceivedResponseAtMillis() {
        return this.d;
    }

    public final Z getResponseHeaders() {
        return this.f;
    }

    public final long getSentRequestAtMillis() {
        return this.c;
    }

    public final boolean isTls() {
        return this.e;
    }

    public final void writeTo(m m0) {
        m0.writeDecimalLong(this.c).writeByte(10);
        m0.writeDecimalLong(this.d).writeByte(10);
        m0.writeDecimalLong((this.e ? 1L : 0L)).writeByte(10);
        Z z0 = this.f;
        m0.writeDecimalLong(((long)z0.size())).writeByte(10);
        int v = z0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            m0.writeUtf8(z0.name(v1)).writeUtf8(": ").writeUtf8(z0.value(v1)).writeByte(10);
        }
    }
}

