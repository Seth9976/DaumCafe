package okio;

import kotlin.jvm.internal.A;

public final class h implements e0 {
    public h() {
        super();
    }

    @Override  // okio.e0
    public void close() {
    }

    @Override  // okio.e0
    public void flush() {
    }

    @Override  // okio.e0
    public j0 timeout() {
        return j0.NONE;
    }

    @Override  // okio.e0
    public void write(l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        l0.skip(v);
    }
}

