package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class w implements h {
    public final h b;
    public final p c;

    public w(h h0, p p0) {
        this.b = h0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__MergeKt.flatMapMerge..inlined.map.1.2 flowKt__MergeKt$flatMapMerge$$inlined$map$1$20 = new FlowKt__MergeKt.flatMapMerge..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(flowKt__MergeKt$flatMapMerge$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

