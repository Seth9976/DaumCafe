package androidx.compose.foundation.gestures;

import U7.a;
import androidx.compose.animation.k0;
import androidx.compose.ui.node.i;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ScrollableNode.updateDefaultFlingBehavior.1 extends Lambda implements a {
    public ScrollableNode.updateDefaultFlingBehavior.1(ScrollableNode scrollableNode0) {
        ScrollableNode.this = scrollableNode0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        e e0 = (e)i.currentValueOf(ScrollableNode.this, CompositionLocalsKt.getLocalDensity());
        ScrollableNode.access$getDefaultFlingBehavior$p(ScrollableNode.this).setFlingDecay(k0.splineBasedDecay(e0));
    }
}

