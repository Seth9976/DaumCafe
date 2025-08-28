package kotlin.coroutines.intrinsics;

import U7.l;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u0000\u001F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001F\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u000E\u0010\u0006\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007H\u0014¢\u0006\u0002\u0010\bR\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"kotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2", "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "label", "", "invokeSuspend", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class IntrinsicsKt__IntrinsicsJvmKt.createCoroutineFromSuspendFunction.2 extends ContinuationImpl {
    final l $block;
    private int label;

    public IntrinsicsKt__IntrinsicsJvmKt.createCoroutineFromSuspendFunction.2(d d0, m m0, l l0) {
        this.$block = l0;
        A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        super(d0, m0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object object0) {
        switch(this.label) {
            case 0: {
                this.label = 1;
                r.throwOnFailure(object0);
                return this.$block.invoke(this);
            }
            case 1: {
                this.label = 2;
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("This coroutine had already completed");
            }
        }
    }
}

