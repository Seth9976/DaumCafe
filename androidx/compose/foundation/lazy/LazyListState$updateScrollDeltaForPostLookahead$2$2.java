package androidx.compose.foundation.lazy;

import O7.d;
import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$2", f = "LazyListState.kt", i = {}, l = {587}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class LazyListState.updateScrollDeltaForPostLookahead.2.2 extends SuspendLambda implements p {
    int label;

    public LazyListState.updateScrollDeltaForPostLookahead.2.2(LazyListState lazyListState0, kotlin.coroutines.d d0) {
        LazyListState.this = lazyListState0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new LazyListState.updateScrollDeltaForPostLookahead.2.2(LazyListState.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((LazyListState.updateScrollDeltaForPostLookahead.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                l0 l00 = f.spring$default(0.0f, 400.0f, O7.a.boxFloat(0.5f), 1, null);
                this.label = 1;
                return SuspendAnimationKt.animateTo$default(LazyListState.access$get_scrollDeltaBetweenPasses$p(LazyListState.this), O7.a.boxFloat(0.0f), l00, true, null, this, 8, null) == object1 ? object1 : L.INSTANCE;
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

