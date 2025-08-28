package i4;

import android.net.Uri;
import androidx.glance.session.m;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache.CacheException;
import h4.M;
import h4.N;
import h4.g;
import h4.i;
import h4.u;
import j4.a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

public final class f implements i {
    public static final int CACHE_IGNORED_REASON_ERROR = 0;
    public static final int CACHE_IGNORED_REASON_UNSET_LENGTH = 1;
    public static final int FLAG_BLOCK_ON_CACHE = 1;
    public static final int FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS = 4;
    public static final int FLAG_IGNORE_CACHE_ON_ERROR = 2;
    public final b a;
    public final i b;
    public final M c;
    public final i d;
    public final k e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public i i;
    public boolean j;
    public Uri k;
    public Uri l;
    public int m;
    public byte[] n;
    public Map o;
    public int p;
    public String q;
    public long r;
    public long s;
    public l t;
    public boolean u;
    public boolean v;
    public long w;

    public f(b b0, i i0) {
        this(b0, i0, 0);
    }

    public f(b b0, i i0, int v) {
        this(b0, i0, new u(), new c(b0, 0x500000L), v, null);
    }

    public f(b b0, i i0, i i1, g g0, int v, e e0) {
        this(b0, i0, i1, g0, v, e0, null);
    }

    public f(b b0, i i0, i i1, g g0, int v, e e0, k k0) {
        super();
        this.o = Collections.emptyMap();
        this.a = b0;
        this.b = i1;
        if(k0 == null) {
            k0 = o.DEFAULT_CACHE_KEY_FACTORY;
        }
        this.e = k0;
        boolean z = true;
        this.f = (v & 1) != 0;
        this.g = (v & 2) != 0;
        if((v & 4) == 0) {
            z = false;
        }
        this.h = z;
        this.d = i0;
        if(g0 != null) {
            this.c = new M(i0, g0);
            return;
        }
        this.c = null;
    }

    public final void a() {
        l l0;
        b b0 = this.a;
        i i0 = this.i;
        if(i0 == null) {
            return;
        }
        try {
            i0.close();
            this.i = null;
            this.j = false;
            l0 = this.t;
        }
        catch(Throwable throwable0) {
            this.i = null;
            this.j = false;
            l l1 = this.t;
            if(l1 != null) {
                ((z)b0).releaseHoleSpan(l1);
                this.t = null;
            }
            throw throwable0;
        }
        if(l0 != null) {
            ((z)b0).releaseHoleSpan(l0);
            this.t = null;
        }
    }

    @Override  // h4.i
    public void addTransferListener(N n0) {
        this.b.addTransferListener(n0);
        this.d.addTransferListener(n0);
    }

    public final void b(Throwable throwable0) {
        if(this.i == this.b || throwable0 instanceof Cache.CacheException) {
            this.u = true;
        }
    }

    public final void c(boolean z) {
        long v3;
        h4.k k0;
        i i2;
        l l1;
        l l0;
        b b0 = this.a;
        if(this.v) {
            l0 = null;
        }
        else if(this.f) {
            try {
                l0 = ((z)b0).startReadWrite(this.q, this.r);
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        }
        else {
            l0 = ((z)b0).startReadWriteNonBlocking(this.q, this.r);
        }
        M m0 = this.c;
        i i0 = this.b;
        i i1 = this.d;
        if(l0 == null) {
            l1 = null;
            i2 = i1;
            k0 = new h4.k(this.k, this.m, this.n, this.r, this.r, this.s, this.q, this.p, this.o);
        }
        else if(l0.isCached) {
            Uri uri0 = Uri.fromFile(l0.file);
            long v = this.r - l0.position;
            long v1 = l0.length - v;
            long v2 = this.s;
            if(v2 != -1L) {
                v1 = Math.min(v1, v2);
            }
            l1 = l0;
            i2 = i0;
            k0 = new h4.k(uri0, this.r, v, v1, this.q, this.p);
        }
        else {
            if(l0.isOpenEnded()) {
                v3 = this.s;
            }
            else {
                v3 = l0.length;
                long v4 = this.s;
                if(v4 != -1L) {
                    v3 = Math.min(v3, v4);
                }
            }
            h4.k k1 = new h4.k(this.k, this.m, this.n, this.r, this.r, v3, this.q, this.p, this.o);
            if(m0 == null) {
                ((z)b0).releaseHoleSpan(l0);
                i2 = i1;
                k0 = k1;
                l1 = null;
            }
            else {
                l1 = l0;
                i2 = m0;
                k0 = k1;
            }
        }
        this.w = this.v || i2 != i1 ? 0x7FFFFFFFFFFFFFFFL : this.r + 0x19000L;
        if(z) {
            a.checkState(this.i == i1);
            if(i2 == i1) {
                return;
            }
            try {
                this.a();
            }
            catch(Throwable throwable0) {
                if(l1.isHoleSpan()) {
                    ((z)b0).releaseHoleSpan(l1);
                }
                throw throwable0;
            }
        }
        if(l1 != null && l1.isHoleSpan()) {
            this.t = l1;
        }
        this.i = i2;
        this.j = k0.length == -1L;
        long v5 = i2.open(k0);
        v v6 = new v();
        if(this.j && v5 != -1L) {
            this.s = v5;
            v.setContentLength(v6, this.r + v5);
        }
        i i3 = this.i;
        if(i3 != i0) {
            Uri uri1 = i3.getUri();
            this.l = uri1;
            v.setRedirectedUri(v6, (this.k.equals(uri1) ? null : this.l));
        }
        if(this.i == m0) {
            ((z)b0).applyContentMetadataMutations(this.q, v6);
        }
    }

    @Override  // h4.i
    public void close() {
        this.k = null;
        this.l = null;
        this.m = 1;
        this.n = null;
        this.o = Collections.emptyMap();
        this.p = 0;
        this.r = 0L;
        this.q = null;
        try {
            this.a();
        }
        catch(Throwable throwable0) {
            this.b(throwable0);
            throw throwable0;
        }
    }

    public final void d() {
        this.s = 0L;
        if(this.i == this.c) {
            v v0 = new v();
            v.setContentLength(v0, this.r);
            ((z)this.a).applyContentMetadataMutations(this.q, v0);
        }
    }

    @Override  // h4.i
    public Map getResponseHeaders() {
        return this.i == this.b ? Collections.emptyMap() : this.d.getResponseHeaders();
    }

    @Override  // h4.i
    public Uri getUri() {
        return this.l;
    }

    @Override  // h4.i
    public long open(h4.k k0) {
        try {
            b b0 = this.a;
            String s = ((m)this.e).buildCacheKey(k0);
            this.q = s;
            Uri uri0 = k0.uri;
            this.k = uri0;
            Uri uri1 = i4.u.getRedirectedUri(((z)b0).getContentMetadata(s));
            if(uri1 != null) {
                uri0 = uri1;
            }
            this.l = uri0;
            this.m = k0.httpMethod;
            this.n = k0.httpBody;
            this.o = k0.httpRequestHeaders;
            this.p = k0.flags;
            this.r = k0.position;
            boolean z = this.g && this.u || this.h && k0.length == -1L;
            this.v = z;
            long v = k0.length;
            if(v != -1L || z) {
                this.s = v;
            }
            else {
                long v1 = i4.u.getContentLength(((z)b0).getContentMetadata(this.q));
                this.s = v1;
                if(v1 != -1L) {
                    long v2 = v1 - k0.position;
                    this.s = v2;
                    if(v2 <= 0L) {
                        throw new DataSourceException(0);
                    }
                }
            }
            this.c(false);
            return this.s;
        }
        catch(Throwable throwable0) {
        }
        this.b(throwable0);
        throw throwable0;
    }

    @Override  // h4.i
    public int read(byte[] arr_b, int v, int v1) {
        if(v1 == 0) {
            return 0;
        }
        if(Long.compare(this.s, 0L) == 0) {
            return -1;
        }
        try {
            if(this.r >= this.w) {
                this.c(true);
            }
            int v2 = this.i.read(arr_b, v, v1);
            if(v2 != -1) {
                this.r += (long)v2;
                long v3 = this.s;
                if(v3 == -1L) {
                    return v2;
                }
                this.s = v3 - ((long)v2);
                return v2;
            }
            if(this.j) {
                this.d();
                return -1;
            }
            if(this.s <= 0L && this.s != -1L) {
                return v2;
            }
            this.a();
            this.c(false);
            return this.read(arr_b, v, v1);
        label_24:
            if(this.j) {
                goto label_25;
            }
            goto label_32;
        }
        catch(IOException iOException0) {
            goto label_24;
        }
        catch(Throwable throwable0) {
            this.b(throwable0);
            throw throwable0;
        }
    label_25:
        for(Throwable throwable1 = iOException0; throwable1 != null; throwable1 = throwable1.getCause()) {
            if(throwable1 instanceof DataSourceException && ((DataSourceException)throwable1).reason == 0) {
                this.d();
                return -1;
            }
        }
    label_32:
        this.b(iOException0);
        throw iOException0;
    }
}

