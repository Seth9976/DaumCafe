package ce;

import kotlin.jvm.internal.A;
import okhttp3.H0;
import okhttp3.j0;
import okio.n;

public final class j extends H0 {
    public final String c;
    public final long d;
    public final n e;

    public j(String s, long v, n n0) {
        A.checkNotNullParameter(n0, "source");
        super();
        this.c = s;
        this.d = v;
        this.e = n0;
    }

    @Override  // okhttp3.H0
    public long contentLength() {
        return this.d;
    }

    @Override  // okhttp3.H0
    public j0 contentType() {
        return this.c == null ? null : j0.Companion.parse(this.c);
    }

    @Override  // okhttp3.H0
    public n source() {
        return this.e;
    }
}

