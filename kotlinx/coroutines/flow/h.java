package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.reflect.d;

public final class H implements h {
    public final h b;
    public final d c;

    public H(h h0, d d0) {
        this.b = h0;
        this.c = d0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, kotlin.coroutines.d d0) {
        FlowKt__TransformKt.filterIsInstance..inlined.filter.2.2 flowKt__TransformKt$filterIsInstance$$inlined$filter$2$20 = new FlowKt__TransformKt.filterIsInstance..inlined.filter.2.2(i0, this.c);
        Object object0 = this.b.collect(flowKt__TransformKt$filterIsInstance$$inlined$filter$2$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

