package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;

public final class FlowKt__TransformKt.filterIsInstance..inlined.filter.1 implements h {
    public final h b;

    public FlowKt__TransformKt.filterIsInstance..inlined.filter.1(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        A.needClassReification();
        FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2 flowKt__TransformKt$filterIsInstance$$inlined$filter$1$20 = new FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2(i0);
        Object object0 = this.b.collect(flowKt__TransformKt$filterIsInstance$$inlined$filter$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.1 extends ContinuationImpl {
            int label;
            Object result;

            public kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.1(FlowKt__TransformKt.filterIsInstance..inlined.filter.1 flowKt__TransformKt$filterIsInstance$$inlined$filter$10, d d0) {
                FlowKt__TransformKt.filterIsInstance..inlined.filter.1.this = flowKt__TransformKt$filterIsInstance$$inlined$filter$10;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return FlowKt__TransformKt.filterIsInstance..inlined.filter.1.this.collect(null, this);
            }
        }

    }

    public Object collect$$forInline(i i0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__TransformKt.filterIsInstance..inlined.filter.1.1(this, d0);
        A.needClassReification();
        FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2 flowKt__TransformKt$filterIsInstance$$inlined$filter$1$20 = new FlowKt__TransformKt.filterIsInstance..inlined.filter.1.2(i0);
        this.b.collect(flowKt__TransformKt$filterIsInstance$$inlined$filter$1$20, d0);
        return L.INSTANCE;
    }
}

