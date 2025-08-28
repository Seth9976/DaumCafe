package androidx.compose.foundation.text.selection;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SelectionAdjustmentKt.updateSelectionBoundary.currentRawLine.2 extends Lambda implements a {
    final int $currentRawOffset;
    final m $info;

    public SelectionAdjustmentKt.updateSelectionBoundary.currentRawLine.2(m m0, int v) {
        this.$info = m0;
        this.$currentRawOffset = v;
        super(0);
    }

    public final Integer invoke() {
        return this.$info.getTextLayoutResult().getLineForOffset(this.$currentRawOffset);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

