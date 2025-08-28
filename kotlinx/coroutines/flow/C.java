package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class c implements b {
    public final h b;

    public c(h h0) {
        super();
        this.b = h0;
    }

    @Override  // kotlinx.coroutines.flow.b
    public Object collect(i i0, d d0) {
        CancellableFlowImpl.collect.2 cancellableFlowImpl$collect$20 = new CancellableFlowImpl.collect.2(i0);
        Object object0 = this.b.collect(cancellableFlowImpl$collect$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

