package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class I implements h {
    public final h b;

    public I(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__TransformKt.filterNotNull..inlined.unsafeTransform.1.2 flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$20 = new FlowKt__TransformKt.filterNotNull..inlined.unsafeTransform.1.2(i0);
        Object object0 = this.b.collect(flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

