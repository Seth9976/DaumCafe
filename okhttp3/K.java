package okhttp3;

import Zd.c;
import java.io.IOException;
import kotlin.jvm.internal.A;
import okhttp3.internal.cache.DiskLruCache.Editor;
import okhttp3.internal.cache.d;
import okio.e0;

public final class k implements d {
    public final DiskLruCache.Editor a;
    public final e0 b;
    public final j c;
    public boolean d;
    public final m e;

    public k(m m0, DiskLruCache.Editor diskLruCache$Editor0) {
        A.checkNotNullParameter(diskLruCache$Editor0, "editor");
        this.e = m0;
        super();
        this.a = diskLruCache$Editor0;
        e0 e00 = diskLruCache$Editor0.newSink(1);
        this.b = e00;
        this.c = new j(m0, this, e00);
    }

    @Override  // okhttp3.internal.cache.d
    public void abort() {
        m m0 = this.e;
        __monitor_enter(m0);
        try {
            if(!this.d) {
                this.d = true;
                m0.setWriteAbortCount$okhttp(m0.getWriteAbortCount$okhttp() + 1);
                goto label_9;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(m0);
        c.closeQuietly(this.b);
        try {
            this.a.abort();
        }
        catch(IOException unused_ex) {
        }
        return;
    label_13:
        __monitor_exit(m0);
    }

    public static final DiskLruCache.Editor access$getEditor$p(k k0) {
        return k0.a;
    }

    @Override  // okhttp3.internal.cache.d
    public e0 body() {
        return this.c;
    }

    public final boolean getDone() {
        return this.d;
    }

    public final void setDone(boolean z) {
        this.d = z;
    }
}

