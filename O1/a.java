package o1;

import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;

public final class a implements AutoCloseable, V {
    public final m b;

    public a(m m0) {
        A.checkNotNullParameter(m0, "coroutineContext");
        super();
        this.b = m0;
    }

    public a(V v0) {
        A.checkNotNullParameter(v0, "coroutineScope");
        this(v0.getCoroutineContext());
    }

    @Override
    public void close() {
        Q0.cancel$default(this.getCoroutineContext(), null, 1, null);
    }

    @Override  // kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.b;
    }
}

