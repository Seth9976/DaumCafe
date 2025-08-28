package androidx.compose.material3.pulltorefresh;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {0, 0, 1, 1}, l = {359, 362}, m = "onRelease", n = {"this", "velocity", "this", "velocity"}, s = {"L$0", "F$0", "L$0", "F$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class PullToRefreshModifierNode.onRelease.1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    int label;
    Object result;

    public PullToRefreshModifierNode.onRelease.1(PullToRefreshModifierNode pullToRefreshModifierNode0, kotlin.coroutines.d d0) {
        PullToRefreshModifierNode.this = pullToRefreshModifierNode0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PullToRefreshModifierNode.access$onRelease(PullToRefreshModifierNode.this, 0.0f, this);
    }
}

