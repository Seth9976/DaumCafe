package kotlinx.coroutines.reactive;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.reactive.FlowSubscription", f = "ReactiveFlow.kt", i = {0}, l = {205}, m = "flowProcessing", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class FlowSubscription.flowProcessing.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public FlowSubscription.flowProcessing.1(f f0, kotlin.coroutines.d d0) {
        f.this = f0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return f.access$flowProcessing(f.this, this);
    }
}

