package androidx.compose.foundation.gestures;

import O.i;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {0x20F}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO/i;", "offset", "<anonymous>", "(LO/i;)LO/i;"}, k = 3, mv = {1, 8, 0})
final class ScrollableNode.setScrollSemanticsActions.2 extends SuspendLambda implements p {
    long J$0;
    int label;

    public ScrollableNode.setScrollSemanticsActions.2(ScrollableNode scrollableNode0, kotlin.coroutines.d d0) {
        ScrollableNode.this = scrollableNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ScrollableNode.setScrollSemanticsActions.2(ScrollableNode.this, d0);
        d1.J$0 = ((i)object0).unbox-impl();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-3MmeM6k(((i)object0).unbox-impl(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke-3MmeM6k(long v, kotlin.coroutines.d d0) {
        return ((ScrollableNode.setScrollSemanticsActions.2)this.create(i.box-impl(v), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = Q.access$semanticsScrollBy-d-4ec7I(ScrollableNode.access$getScrollingLogic$p(ScrollableNode.this), this.J$0, this);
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
}

