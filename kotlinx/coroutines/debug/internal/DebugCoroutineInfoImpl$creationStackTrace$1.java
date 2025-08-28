package kotlinx.coroutines.debug.internal;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;
import kotlin.sequences.v;

@d(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$creationStackTrace$1", f = "DebugCoroutineInfoImpl.kt", i = {}, l = {0xA2}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/v;", "Ljava/lang/StackTraceElement;", "Lkotlin/L;", "<anonymous>", "(Lkotlin/sequences/v;)V"}, k = 3, mv = {1, 9, 0})
final class DebugCoroutineInfoImpl.creationStackTrace.1 extends RestrictedSuspendLambda implements p {
    final kotlinx.coroutines.debug.internal.p $bottom;
    private Object L$0;
    int label;

    public DebugCoroutineInfoImpl.creationStackTrace.1(h h0, kotlinx.coroutines.debug.internal.p p0, kotlin.coroutines.d d0) {
        h.this = h0;
        this.$bottom = p0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DebugCoroutineInfoImpl.creationStackTrace.1(h.this, this.$bottom, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(v v0, kotlin.coroutines.d d0) {
        return ((DebugCoroutineInfoImpl.creationStackTrace.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                return h.access$yieldFrames(h.this, ((v)this.L$0), this.$bottom.getCallerFrame(), this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

