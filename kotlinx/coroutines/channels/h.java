package kotlinx.coroutines.channels;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class h implements C1 {
    public final r b;
    public final s c;

    public h(r r0) {
        super();
        this.b = r0;
        A.checkNotNull(r0, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
        this.c = (s)r0;
    }

    public final r getCont() {
        return this.b;
    }

    @Override  // kotlinx.coroutines.C1
    public void invokeOnCancellation(K k0, int v) {
        this.c.invokeOnCancellation(k0, v);
    }
}

