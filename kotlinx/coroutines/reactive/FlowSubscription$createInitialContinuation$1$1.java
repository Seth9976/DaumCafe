package kotlinx.coroutines.reactive;

import U7.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class FlowSubscription.createInitialContinuation.1.1 extends FunctionReferenceImpl implements l {
    public FlowSubscription.createInitialContinuation.1.1(Object object0) {
        super(1, object0, f.class, "flowProcessing", "flowProcessing(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((d)object0));
    }

    public final Object invoke(d d0) {
        return f.access$flowProcessing(((f)this.receiver), d0);
    }
}

