package kotlinx.coroutines.flow;

import O7.a;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class FlowKt__CollectKt.collectIndexed.2 implements i {
    public int b;
    public final q c;

    public FlowKt__CollectKt.collectIndexed.2(q q0) {
        this.c = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        int v = this.b;
        this.b = v + 1;
        if(v < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        Object object1 = this.c.invoke(a.boxInt(v), object0, d0);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.FlowKt__CollectKt.collectIndexed.2.emit.1 extends ContinuationImpl {
            int label;
            Object result;

            public kotlinx.coroutines.flow.FlowKt__CollectKt.collectIndexed.2.emit.1(FlowKt__CollectKt.collectIndexed.2 flowKt__CollectKt$collectIndexed$20, d d0) {
                FlowKt__CollectKt.collectIndexed.2.this = flowKt__CollectKt$collectIndexed$20;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return FlowKt__CollectKt.collectIndexed.2.this.emit(null, this);
            }
        }

    }

    public Object emit$$forInline(Object object0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__CollectKt.collectIndexed.2.emit.1(this, d0);
        int v = this.b;
        this.b = v + 1;
        if(v < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        this.c.invoke(v, object0, d0);
        return L.INSTANCE;
    }
}

