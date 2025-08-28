package okhttp3;

import java.io.File;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import okio.N;
import okio.g0;
import okio.m;

public final class x0 extends B0 {
    public final j0 a;
    public final File b;

    public x0(j0 j00, File file0) {
        this.a = j00;
        this.b = file0;
        super();
    }

    @Override  // okhttp3.B0
    public long contentLength() {
        return this.b.length();
    }

    @Override  // okhttp3.B0
    public j0 contentType() {
        return this.a;
    }

    @Override  // okhttp3.B0
    public void writeTo(m m0) {
        A.checkNotNullParameter(m0, "sink");
        g0 g00 = N.source(this.b);
        try {
            m0.writeAll(g00);
        }
        catch(Throwable throwable0) {
            c.closeFinally(g00, throwable0);
            throw throwable0;
        }
        c.closeFinally(g00, null);
    }
}

