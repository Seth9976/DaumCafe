package okhttp3;

import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.m;

public final class y0 extends B0 {
    public final j0 a;
    public final ByteString b;

    public y0(j0 j00, ByteString byteString0) {
        this.a = j00;
        this.b = byteString0;
        super();
    }

    @Override  // okhttp3.B0
    public long contentLength() {
        return (long)this.b.size();
    }

    @Override  // okhttp3.B0
    public j0 contentType() {
        return this.a;
    }

    @Override  // okhttp3.B0
    public void writeTo(m m0) {
        A.checkNotNullParameter(m0, "sink");
        m0.write(this.b);
    }
}

