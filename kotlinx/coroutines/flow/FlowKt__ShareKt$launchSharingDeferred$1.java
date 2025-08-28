package kotlinx.coroutines.flow;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.V;

@d(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", i = {}, l = {0x150}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class FlowKt__ShareKt.launchSharingDeferred.1 extends SuspendLambda implements p {
    final A $result;
    final h $upstream;
    private Object L$0;
    int label;

    public FlowKt__ShareKt.launchSharingDeferred.1(h h0, A a0, kotlin.coroutines.d d0) {
        this.$upstream = h0;
        this.$result = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new FlowKt__ShareKt.launchSharingDeferred.1(this.$upstream, this.$result, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((FlowKt__ShareKt.launchSharingDeferred.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                try {
                    F f0 = new F(new Ref.ObjectRef(), v0, this.$result);
                    this.label = 1;
                    return this.$upstream.collect(f0, this) == object1 ? object1 : L.INSTANCE;
                label_10:
                    r.throwOnFailure(object0);
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    ((B)this.$result).completeExceptionally(throwable0);
                    throw throwable0;
                }
            }
            case 1: {
                goto label_10;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

