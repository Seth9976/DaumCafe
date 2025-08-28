package okhttp3.internal.cache;

import Zd.c;
import ce.d;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.X;
import okhttp3.Z;
import okhttp3.p;
import okhttp3.w0;

public final class f {
    public final long a;
    public final w0 b;
    public final D0 c;
    public final Date d;
    public final String e;
    public final Date f;
    public final String g;
    public final Date h;
    public final long i;
    public final long j;
    public final String k;
    public final int l;

    public f(long v, w0 w00, D0 d00) {
        A.checkNotNullParameter(w00, "request");
        super();
        this.a = v;
        this.b = w00;
        this.c = d00;
        this.l = -1;
        if(d00 != null) {
            this.i = d00.sentRequestAtMillis();
            this.j = d00.receivedResponseAtMillis();
            Z z0 = d00.headers();
            int v1 = z0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                String s = z0.name(v2);
                String s1 = z0.value(v2);
                if(N.equals(s, "Date", true)) {
                    this.d = d.toHttpDateOrNull(s1);
                    this.e = s1;
                }
                else if(N.equals(s, "Expires", true)) {
                    this.h = d.toHttpDateOrNull(s1);
                }
                else if(N.equals(s, "Last-Modified", true)) {
                    this.f = d.toHttpDateOrNull(s1);
                    this.g = s1;
                }
                else if(N.equals(s, "ETag", true)) {
                    this.k = s1;
                }
                else if(N.equals(s, "Age", true)) {
                    this.l = c.toNonNegativeInt(s1, -1);
                }
            }
        }
    }

    public final g compute() {
        String s1;
        Date date3;
        long v5;
        g g0;
        w0 w00 = this.b;
        D0 d00 = this.c;
        if(d00 == null) {
            g0 = new g(w00, null);
            return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
        }
        if(w00.isHttps() && d00.handshake() == null) {
            g0 = new g(w00, null);
            return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
        }
        if(!g.Companion.isCacheable(d00, w00)) {
            g0 = new g(w00, null);
            return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
        }
        p p0 = w00.cacheControl();
        if(!p0.noCache() && w00.header("If-Modified-Since") == null && w00.header("If-None-Match") == null) {
            p p1 = d00.cacheControl();
            long v = this.j;
            Date date0 = this.d;
            long v1 = date0 == null ? 0L : Math.max(0L, v - date0.getTime());
            int v2 = this.l;
            if(v2 != -1) {
                v1 = Math.max(v1, TimeUnit.SECONDS.toMillis(((long)v2)));
            }
            long v3 = this.i;
            long v4 = v1 + (v - this.i) + (this.a - v);
            A.checkNotNull(d00);
            p p2 = d00.cacheControl();
            Date date1 = this.f;
            Date date2 = this.h;
            if(p2.maxAgeSeconds() != -1) {
                v5 = TimeUnit.SECONDS.toMillis(((long)p2.maxAgeSeconds()));
            }
            else if(date2 != null) {
                if(date0 != null) {
                    v = date0.getTime();
                }
                long v6 = date2.getTime() - v;
                v5 = v6 > 0L ? v6 : 0L;
            }
            else if(date1 == null || d00.request().url().query() != null) {
                v5 = 0L;
            }
            else {
                if(date0 != null) {
                    v3 = date0.getTime();
                }
                A.checkNotNull(date1);
                long v7 = v3 - date1.getTime();
                v5 = v7 > 0L ? v7 / 10L : 0L;
            }
            if(p0.maxAgeSeconds() == -1) {
                date3 = date1;
            }
            else {
                date3 = date1;
                v5 = Math.min(v5, TimeUnit.SECONDS.toMillis(((long)p0.maxAgeSeconds())));
            }
            long v8 = p0.minFreshSeconds() == -1 ? 0L : TimeUnit.SECONDS.toMillis(((long)p0.minFreshSeconds()));
            long v9 = p1.mustRevalidate() || p0.maxStaleSeconds() == -1 ? 0L : TimeUnit.SECONDS.toMillis(((long)p0.maxStaleSeconds()));
            if(!p1.noCache()) {
                long v10 = v8 + v4;
                if(v10 < v9 + v5) {
                    C0 c00 = d00.newBuilder();
                    if(Long.compare(v10, v5) >= 0) {
                        c00.addHeader("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if(v4 > 86400000L) {
                        A.checkNotNull(d00);
                        if(d00.cacheControl().maxAgeSeconds() == -1 && date2 == null) {
                            c00.addHeader("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                    }
                    g0 = new g(null, c00.build());
                    return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
                }
            }
            String s = this.k;
            if(s != null) {
                s1 = "If-None-Match";
                goto label_78;
            }
            boolean z = false;
            if(date3 != null) {
                z = true;
                s = this.g;
            }
            else if(date0 != null) {
                z = true;
                s = this.e;
            }
            if(z) {
                s1 = "If-Modified-Since";
            label_78:
                X x0 = w00.headers().newBuilder();
                A.checkNotNull(s);
                x0.addLenient$okhttp(s1, s);
                g0 = new g(w00.newBuilder().headers(x0.build()).build(), d00);
                return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
            }
            g0 = new g(w00, null);
            return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
        }
        g0 = new g(w00, null);
        return g0.getNetworkRequest() == null || !w00.cacheControl().onlyIfCached() ? g0 : new g(null, null);
    }

    public final w0 getRequest$okhttp() {
        return this.b;
    }
}

