package Qb;

import E9.f;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import okhttp3.H0;
import okhttp3.d0;
import okhttp3.j0;

public final class s extends H0 {
    public final d0 c;
    public final H0 d;
    public final u e;
    public final l f;

    public s(d0 d00, H0 h00, u u0) {
        A.checkNotNullParameter(d00, "url");
        A.checkNotNullParameter(h00, "responseBody");
        A.checkNotNullParameter(u0, "progressListener");
        super();
        this.c = d00;
        this.d = h00;
        this.e = u0;
        this.f = n.lazy(new f(this, 6));
    }

    public static final u access$getProgressListener$p(s s0) {
        return s0.e;
    }

    public static final H0 access$getResponseBody$p(s s0) {
        return s0.d;
    }

    public static final d0 access$getUrl$p(s s0) {
        return s0.c;
    }

    @Override  // okhttp3.H0
    public long contentLength() {
        return this.d.contentLength();
    }

    @Override  // okhttp3.H0
    public j0 contentType() {
        return this.d.contentType();
    }

    @Override  // okhttp3.H0
    public okio.n source() {
        return (okio.n)this.f.getValue();
    }
}

