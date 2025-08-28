package kotlinx.coroutines.flow;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", i = {0}, l = {0xD4}, m = "invokeSafely$FlowKt__EmittersKt", n = {"cause"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class FlowKt__EmittersKt.invokeSafely.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public FlowKt__EmittersKt.invokeSafely.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return FlowKt__EmittersKt.access$invokeSafely$FlowKt__EmittersKt(null, null, null, this);
    }
}

