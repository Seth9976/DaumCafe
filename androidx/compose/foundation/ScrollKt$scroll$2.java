package androidx.compose.foundation;

import U7.q;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ScrollKt.scroll.2 extends Lambda implements q {
    final E $flingBehavior;
    final boolean $isScrollable;
    final boolean $isVertical;
    final boolean $reverseScrolling;
    final ScrollState $state;

    public ScrollKt.scroll.2(ScrollState scrollState0, boolean z, E e0, boolean z1, boolean z2) {
        this.$state = scrollState0;
        this.$reverseScrolling = z;
        this.$flingBehavior = e0;
        this.$isScrollable = z1;
        this.$isVertical = z2;
        super(3);
    }

    public final w invoke(w w0, o o0, int v) {
        ((s)o0).startReplaceGroup(1478351300);
        w w1 = w0.scrollingContainer(new ScrollSemanticsElement(this.$state, this.$reverseScrolling, this.$flingBehavior, this.$isScrollable, this.$isVertical), this.$state, (this.$isVertical ? Orientation.Vertical : Orientation.Horizontal), this.$isScrollable, this.$reverseScrolling, this.$flingBehavior, this.$state.getInternalInteractionSource$foundation_release(), null, ((s)o0), 0, 0x40).then(new ScrollingLayoutElement(this.$state, this.$reverseScrolling, this.$isVertical));
        ((s)o0).endReplaceGroup();
        return w1;
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
    }
}

