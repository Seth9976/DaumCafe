package okhttp3;

import kotlin.jvm.internal.A;
import okio.m;

public final class z0 extends B0 {
    public final j0 a;
    public final int b;
    public final byte[] c;
    public final int d;

    public z0(j0 j00, byte[] arr_b, int v, int v1) {
        this.a = j00;
        this.b = v;
        this.c = arr_b;
        this.d = v1;
        super();
    }

    @Override  // okhttp3.B0
    public long contentLength() {
        return (long)this.b;
    }

    @Override  // okhttp3.B0
    public j0 contentType() {
        return this.a;
    }

    @Override  // okhttp3.B0
    public void writeTo(m m0) {
        A.checkNotNullParameter(m0, "sink");
        m0.write(this.c, this.d, this.b);
    }
}

