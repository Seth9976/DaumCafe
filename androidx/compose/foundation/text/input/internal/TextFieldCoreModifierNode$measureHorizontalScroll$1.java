package androidx.compose.foundation.text.input.internal;

import U7.l;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldCoreModifierNode.measureHorizontalScroll.1 extends Lambda implements l {
    final N0 $placeable;
    final q0 $this_measureHorizontalScroll;
    final int $width;

    public TextFieldCoreModifierNode.measureHorizontalScroll.1(n0 n00, q0 q00, int v, N0 n01) {
        n0.this = n00;
        this.$this_measureHorizontalScroll = q00;
        this.$width = v;
        this.$placeable = n01;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        long v = n0.access$getTextFieldState$p(n0.this).getVisualText().getSelection-d9O1mEE();
        LayoutDirection layoutDirection0 = this.$this_measureHorizontalScroll.getLayoutDirection();
        n0.access$updateScrollState-tIlFzwE(n0.this, this.$this_measureHorizontalScroll, this.$width, this.$placeable.getWidth(), v, layoutDirection0);
        int v1 = n0.access$getScrollState$p(n0.this).getValue();
        M0.placeRelative$default(m00, this.$placeable, -v1, 0, 0.0f, 4, null);
    }
}

