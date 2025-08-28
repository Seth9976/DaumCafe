package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class x implements h {
    public final h b;

    public x(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__MergeKt.flattenConcat.1.1 flowKt__MergeKt$flattenConcat$1$10 = new FlowKt__MergeKt.flattenConcat.1.1(i0);
        Object object0 = this.b.collect(flowKt__MergeKt$flattenConcat$1$10, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

