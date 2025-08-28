package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class FlowKt__CollectKt.collect.3 implements i {
    public final p b;

    public FlowKt__CollectKt.collect.3(p p0) {
        this.b = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        Object object1 = this.b.invoke(object0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.FlowKt__CollectKt.collect.3.emit.1 extends ContinuationImpl {
            int label;
            Object result;

            public kotlinx.coroutines.flow.FlowKt__CollectKt.collect.3.emit.1(FlowKt__CollectKt.collect.3 flowKt__CollectKt$collect$30, d d0) {
                FlowKt__CollectKt.collect.3.this = flowKt__CollectKt$collect$30;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return FlowKt__CollectKt.collect.3.this.emit(null, this);
            }
        }

    }

    public Object emit$$forInline(Object object0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__CollectKt.collect.3.emit.1(this, d0);
        this.b.invoke(object0, d0);
        return L.INSTANCE;
    }
}

