package okhttp3;

import be.k;
import ce.h;
import fe.c;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import kotlin.f;
import kotlin.jvm.internal.A;
import okhttp3.internal.cache.DiskLruCache.Editor;
import okhttp3.internal.cache.d;
import okhttp3.internal.cache.n;

public final class m implements Closeable, Flushable {
    public static final g Companion;
    public final n b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    @f
    public final File -deprecated_directory() {
        return this.b.getDirectory();
    }

    static {
        m.Companion = new g(null);
    }

    public m(File file0, long v) {
        A.checkNotNullParameter(file0, "directory");
        this(file0, v, c.SYSTEM);
    }

    public m(File file0, long v, c c0) {
        A.checkNotNullParameter(file0, "directory");
        A.checkNotNullParameter(c0, "fileSystem");
        super();
        this.b = new n(c0, file0, 201105, 2, v, k.INSTANCE);
    }

    @Override
    public void close() {
        this.b.close();
    }

    public final void delete() {
        this.b.delete();
    }

    public final File directory() {
        return this.b.getDirectory();
    }

    public final void evictAll() {
        this.b.evictAll();
    }

    @Override
    public void flush() {
        this.b.flush();
    }

    public final D0 get$okhttp(w0 w00) {
        i i0;
        okhttp3.internal.cache.k k0;
        A.checkNotNullParameter(w00, "request");
        String s = m.Companion.key(w00.url());
        try {
            k0 = this.b.get(s);
            if(k0 == null) {
                return null;
            }
            goto label_5;
        }
        catch(IOException unused_ex) {
        }
        return null;
        try {
        label_5:
            i0 = new i(k0.getSource(0));
        }
        catch(IOException unused_ex) {
            Zd.c.closeQuietly(k0);
            return null;
        }
        D0 d00 = i0.response(k0);
        if(!i0.matches(w00, d00)) {
            H0 h00 = d00.body();
            if(h00 != null) {
                Zd.c.closeQuietly(h00);
            }
            return null;
        }
        return d00;
    }

    public final n getCache$okhttp() {
        return this.b;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.d;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.c;
    }

    public final int hitCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.f;
    }

    public final void initialize() {
        this.b.initialize();
    }

    public final boolean isClosed() {
        return this.b.isClosed();
    }

    public static final String key(d0 d00) {
        return m.Companion.key(d00);
    }

    public final long maxSize() {
        return this.b.getMaxSize();
    }

    public final int networkCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.e;
    }

    public final d put$okhttp(D0 d00) {
        DiskLruCache.Editor diskLruCache$Editor0;
        A.checkNotNullParameter(d00, "response");
        String s = d00.request().method();
        if(h.INSTANCE.invalidatesCache(d00.request().method())) {
            try {
                this.remove$okhttp(d00.request());
            }
            catch(IOException unused_ex) {
            }
            return null;
        }
        if(!A.areEqual(s, "GET")) {
            return null;
        }
        g g0 = m.Companion;
        if(g0.hasVaryAll(d00)) {
            return null;
        }
        i i0 = new i(d00);
        try {
            String s1 = g0.key(d00.request().url());
            diskLruCache$Editor0 = null;
            diskLruCache$Editor0 = n.edit$default(this.b, s1, 0L, 2, null);
            if(diskLruCache$Editor0 != null) {
                i0.writeTo(diskLruCache$Editor0);
                return new okhttp3.k(this, diskLruCache$Editor0);
            }
        }
        catch(IOException unused_ex) {
            if(diskLruCache$Editor0 != null) {
                try {
                    diskLruCache$Editor0.abort();
                }
                catch(IOException unused_ex) {
                }
            }
        }
        return null;
    }

    public final void remove$okhttp(w0 w00) {
        A.checkNotNullParameter(w00, "request");
        String s = m.Companion.key(w00.url());
        this.b.remove(s);
    }

    public final int requestCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.g;
    }

    public final void setWriteAbortCount$okhttp(int v) {
        this.d = v;
    }

    public final void setWriteSuccessCount$okhttp(int v) {
        this.c = v;
    }

    public final long size() {
        return this.b.size();
    }

    public final void trackConditionalCacheHit$okhttp() {
        __monitor_enter(this);
        ++this.f;
        __monitor_exit(this);
    }

    public final void trackResponse$okhttp(okhttp3.internal.cache.g g0) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(g0, "cacheStrategy");
            ++this.g;
            if(g0.getNetworkRequest() != null) {
                ++this.e;
            }
            else if(g0.getCacheResponse() != null) {
                ++this.f;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void update$okhttp(D0 d00, D0 d01) {
        DiskLruCache.Editor diskLruCache$Editor0;
        A.checkNotNullParameter(d00, "cached");
        A.checkNotNullParameter(d01, "network");
        i i0 = new i(d01);
        H0 h00 = d00.body();
        A.checkNotNull(h00, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        okhttp3.internal.cache.k k0 = ((okhttp3.f)h00).getSnapshot();
        try {
            diskLruCache$Editor0 = null;
            diskLruCache$Editor0 = k0.edit();
            if(diskLruCache$Editor0 != null) {
                i0.writeTo(diskLruCache$Editor0);
                diskLruCache$Editor0.commit();
            }
        }
        catch(IOException unused_ex) {
            if(diskLruCache$Editor0 != null) {
                try {
                    diskLruCache$Editor0.abort();
                }
                catch(IOException unused_ex) {
                }
            }
        }
    }

    public final Iterator urls() {
        return new l(this);
    }

    public final int writeAbortCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d;
    }

    public final int writeSuccessCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.c;
    }
}

