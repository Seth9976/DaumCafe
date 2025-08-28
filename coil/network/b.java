package coil.network;

import coil.util.Time;
import coil.util.q;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okhttp3.Z;
import okhttp3.p;
import okhttp3.w0;

public final class b {
    public final w0 a;
    public final CacheResponse b;
    public final Date c;
    public final String d;
    public final Date e;
    public final String f;
    public final Date g;
    public final long h;
    public final long i;
    public final String j;
    public final int k;

    public b(w0 w00, CacheResponse cacheResponse0) {
        super();
        this.a = w00;
        this.b = cacheResponse0;
        this.k = -1;
        if(cacheResponse0 != null) {
            this.h = cacheResponse0.getSentRequestAtMillis();
            this.i = cacheResponse0.getReceivedResponseAtMillis();
            Z z0 = cacheResponse0.getResponseHeaders();
            int v = z0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                String s = z0.name(v1);
                if(N.equals(s, "Date", true)) {
                    this.c = z0.getDate("Date");
                    this.d = z0.value(v1);
                }
                else if(N.equals(s, "Expires", true)) {
                    this.g = z0.getDate("Expires");
                }
                else if(N.equals(s, "Last-Modified", true)) {
                    this.e = z0.getDate("Last-Modified");
                    this.f = z0.value(v1);
                }
                else if(N.equals(s, "ETag", true)) {
                    this.j = z0.value(v1);
                }
                else if(N.equals(s, "Age", true)) {
                    this.k = q.toNonNegativeInt(z0.value(v1), -1);
                }
            }
        }
    }

    public final c compute() {
        long v10;
        Date date3;
        long v6;
        w0 w00 = this.a;
        CacheResponse cacheResponse0 = this.b;
        if(cacheResponse0 == null) {
            return new c(w00, null, null);
        }
        if(w00.isHttps() && !cacheResponse0.isTls()) {
            return new c(w00, null, null);
        }
        p p0 = cacheResponse0.getCacheControl();
        if(!c.Companion.isCacheable(w00, cacheResponse0)) {
            return new c(w00, null, null);
        }
        p p1 = w00.cacheControl();
        if(!p1.noCache() && w00.header("If-Modified-Since") == null && w00.header("If-None-Match") == null) {
            long v = this.i;
            Date date0 = this.c;
            long v1 = date0 == null ? 0L : Math.max(0L, v - date0.getTime());
            int v2 = this.k;
            if(v2 != -1) {
                v1 = Math.max(v1, TimeUnit.SECONDS.toMillis(((long)v2)));
            }
            long v3 = Time.INSTANCE.currentMillis();
            long v4 = v1 + (v - this.h) + (v3 - v);
            A.checkNotNull(cacheResponse0);
            p p2 = cacheResponse0.getCacheControl();
            long v5 = this.h;
            Date date1 = this.e;
            if(p2.maxAgeSeconds() == -1) {
                Date date2 = this.g;
                if(date2 != null) {
                    if(date0 != null) {
                        v = date0.getTime();
                    }
                    long v7 = date2.getTime() - v;
                    v6 = v7 > 0L ? v7 : 0L;
                }
                else if(date1 == null || w00.url().query() != null) {
                    v6 = 0L;
                }
                else {
                    if(date0 != null) {
                        v5 = date0.getTime();
                    }
                    A.checkNotNull(date1);
                    long v8 = v5 - date1.getTime();
                    v6 = v8 > 0L ? v8 / 10L : 0L;
                }
            }
            else {
                v6 = TimeUnit.SECONDS.toMillis(((long)p2.maxAgeSeconds()));
            }
            if(p1.maxAgeSeconds() != -1) {
                v6 = Math.min(v6, TimeUnit.SECONDS.toMillis(((long)p1.maxAgeSeconds())));
            }
            long v9 = p1.minFreshSeconds() == -1 ? 0L : TimeUnit.SECONDS.toMillis(((long)p1.minFreshSeconds()));
            if(p0.mustRevalidate() || p1.maxStaleSeconds() == -1) {
                date3 = date0;
                v10 = 0L;
            }
            else {
                date3 = date0;
                v10 = TimeUnit.SECONDS.toMillis(((long)p1.maxStaleSeconds()));
            }
            if(!p0.noCache() && v4 + v9 < v6 + v10) {
                return new c(null, cacheResponse0, null);
            }
            String s = this.j;
            if(s != null) {
                A.checkNotNull(s);
                return new c(w00.newBuilder().addHeader("If-None-Match", s).build(), cacheResponse0, null);
            }
            if(date1 != null) {
                A.checkNotNull(this.f);
                return new c(w00.newBuilder().addHeader("If-Modified-Since", this.f).build(), cacheResponse0, null);
            }
            if(date3 != null) {
                A.checkNotNull(this.d);
                return new c(w00.newBuilder().addHeader("If-Modified-Since", this.d).build(), cacheResponse0, null);
            }
            return new c(w00, null, null);
        }
        return new c(w00, null, null);
    }
}

