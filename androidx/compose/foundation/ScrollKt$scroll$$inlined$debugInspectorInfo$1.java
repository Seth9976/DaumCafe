package androidx.compose.foundation;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.foundation.gestures.E;
import androidx.compose.ui.platform.N0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/platform/N0;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ScrollKt.scroll..inlined.debugInspectorInfo.1 extends Lambda implements l {
    final E $flingBehavior$inlined;
    final boolean $isScrollable$inlined;
    final boolean $isVertical$inlined;
    final boolean $reverseScrolling$inlined;
    final ScrollState $state$inlined;

    public ScrollKt.scroll..inlined.debugInspectorInfo.1(ScrollState scrollState0, boolean z, E e0, boolean z1, boolean z2) {
        this.$state$inlined = scrollState0;
        this.$reverseScrolling$inlined = z;
        this.$flingBehavior$inlined = e0;
        this.$isScrollable$inlined = z1;
        this.$isVertical$inlined = z2;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((N0)object0));
        return L.INSTANCE;
    }

    public final void invoke(N0 n00) {
        n00.setName("scroll");
        n00.getProperties().set("state", this.$state$inlined);
        j0.k(this.$reverseScrolling$inlined, n00.getProperties(), "reverseScrolling", n00).set("flingBehavior", this.$flingBehavior$inlined);
        j0.k(this.$isScrollable$inlined, n00.getProperties(), "isScrollable", n00).set("isVertical", Boolean.valueOf(this.$isVertical$inlined));
    }
}

