package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1 implements h {
    public final h b;
    public final p c;

    public FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1(h h0, p p0) {
        this.b = h0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2 flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$20 = new FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2(i0, this.c);
        Object object0 = this.b.collect(flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.1 extends ContinuationImpl {
            int label;
            Object result;

            public kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.1(FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1 flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$10, d d0) {
                FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.this = flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$10;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.this.collect(null, this);
            }
        }

    }

    public Object collect$$forInline(i i0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.1(this, d0);
        FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2 flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$20 = new FlowKt__TransformKt.mapNotNull..inlined.unsafeTransform.1.2(i0, this.c);
        this.b.collect(flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$20, d0);
        return L.INSTANCE;
    }
}

