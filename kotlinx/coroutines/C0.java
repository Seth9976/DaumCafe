package kotlinx.coroutines;

import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.selects.g;

public class c0 extends a implements b0 {
    public c0(m m0, boolean z) {
        super(m0, true, z);
    }

    @Override  // kotlinx.coroutines.b0
    public Object await(d d0) {
        return this.c(d0);
    }

    @Override  // kotlinx.coroutines.b0
    public Object getCompleted() {
        return this.getCompletedInternal$kotlinx_coroutines_core();
    }

    @Override  // kotlinx.coroutines.b0
    public g getOnAwait() {
        g g0 = this.m();
        A.checkNotNull(g0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.DeferredCoroutine>");
        return g0;
    }
}

