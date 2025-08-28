package okhttp3;

import Zd.c;
import kotlin.jvm.internal.A;
import okhttp3.internal.cache.k;
import okio.N;
import okio.n;

public final class f extends H0 {
    public final k c;
    public final String d;
    public final String e;
    public final n f;

    public f(k k0, String s, String s1) {
        A.checkNotNullParameter(k0, "snapshot");
        super();
        this.c = k0;
        this.d = s;
        this.e = s1;
        this.f = N.buffer(new e(k0.getSource(1), this));
    }

    @Override  // okhttp3.H0
    public long contentLength() {
        return this.e == null ? -1L : c.toLongOrDefault(this.e, -1L);
    }

    @Override  // okhttp3.H0
    public j0 contentType() {
        return this.d == null ? null : j0.Companion.parse(this.d);
    }

    public final k getSnapshot() {
        return this.c;
    }

    @Override  // okhttp3.H0
    public n source() {
        return this.f;
    }
}

