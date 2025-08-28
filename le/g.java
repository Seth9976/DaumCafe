package le;

import java.io.Closeable;
import kotlin.jvm.internal.A;
import okio.m;
import okio.n;

public abstract class g implements Closeable {
    public final boolean b;
    public final n c;
    public final m d;

    public g(boolean z, n n0, m m0) {
        A.checkNotNullParameter(n0, "source");
        A.checkNotNullParameter(m0, "sink");
        super();
        this.b = z;
        this.c = n0;
        this.d = m0;
    }

    public final boolean getClient() {
        return this.b;
    }

    public final m getSink() {
        return this.d;
    }

    public final n getSource() {
        return this.c;
    }
}

