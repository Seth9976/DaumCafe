package kotlinx.coroutines.flow;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", i = {0}, l = {330}, m = "collectTo", n = {"scope"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class CallbackFlowBuilder.collectTo.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public CallbackFlowBuilder.collectTo.1(a a0, kotlin.coroutines.d d0) {
        a.this = a0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return a.this.b(null, this);
    }
}

