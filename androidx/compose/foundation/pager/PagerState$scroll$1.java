package androidx.compose.foundation.pager;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 1}, l = {629, 634}, m = "scroll$suspendImpl", n = {"$this", "scrollPriority", "block", "$this"}, s = {"L$0", "L$1", "L$2", "L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class PagerState.scroll.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public PagerState.scroll.1(PagerState pagerState0, kotlin.coroutines.d d0) {
        PagerState.this = pagerState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PagerState.d(PagerState.this, null, null, this);
    }
}

