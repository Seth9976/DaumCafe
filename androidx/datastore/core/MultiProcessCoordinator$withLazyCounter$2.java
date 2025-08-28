package androidx.datastore.core;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.datastore.core.MultiProcessCoordinator$withLazyCounter$2", f = "MultiProcessCoordinator.android.kt", i = {}, l = {0xA3}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001A\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008A@"}, d2 = {"T", "Lkotlinx/coroutines/V;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class MultiProcessCoordinator.withLazyCounter.2 extends SuspendLambda implements p {
    final p $block;
    int label;

    public MultiProcessCoordinator.withLazyCounter.2(p p0, MultiProcessCoordinator multiProcessCoordinator0, kotlin.coroutines.d d0) {
        this.$block = p0;
        MultiProcessCoordinator.this = multiProcessCoordinator0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new MultiProcessCoordinator.withLazyCounter.2(this.$block, MultiProcessCoordinator.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((MultiProcessCoordinator.withLazyCounter.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                G g0 = MultiProcessCoordinator.access$getSharedCounter(MultiProcessCoordinator.this);
                this.label = 1;
                object0 = this.$block.invoke(g0, this);
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object invokeSuspend$$forInline(Object object0) {
        G g0 = MultiProcessCoordinator.access$getSharedCounter(MultiProcessCoordinator.this);
        return this.$block.invoke(g0, this);
    }
}

