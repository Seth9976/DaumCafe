package androidx.compose.material3.pulltorefresh;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {0}, l = {400}, m = "animateToThreshold", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class PullToRefreshModifierNode.animateToThreshold.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public PullToRefreshModifierNode.animateToThreshold.1(PullToRefreshModifierNode pullToRefreshModifierNode0, kotlin.coroutines.d d0) {
        PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PullToRefreshModifierNode.access$animateToThreshold(PullToRefreshModifierNode.this, this);
    }
}

