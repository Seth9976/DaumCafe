package androidx.compose.foundation;

import U7.a;
import androidx.compose.ui.node.k;
import g0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class MarqueeModifierNode.spacingPx.2 extends Lambda implements a {
    final f0 $spacing;

    public MarqueeModifierNode.spacingPx.2(f0 f00, MarqueeModifierNode marqueeModifierNode0) {
        this.$spacing = f00;
        MarqueeModifierNode.this = marqueeModifierNode0;
        super(0);
    }

    public final Integer invoke() {
        e e0 = k.requireDensity(MarqueeModifierNode.this);
        int v = MarqueeModifierNode.access$getContentWidth(MarqueeModifierNode.this);
        int v1 = MarqueeModifierNode.access$getContainerWidth(MarqueeModifierNode.this);
        return this.$spacing.calculateSpacing(e0, v, v1);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

