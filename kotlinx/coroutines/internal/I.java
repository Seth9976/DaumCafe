package kotlinx.coroutines.internal;

import kotlin.coroutines.m;
import kotlinx.coroutines.V;

public final class i implements V {
    public final m b;

    public i(m m0) {
        super();
        this.b = m0;
    }

    @Override  // kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.b;
    }

    @Override
    public String toString() {
        return "CoroutineScope(coroutineContext=" + this.getCoroutineContext() + ')';
    }
}

